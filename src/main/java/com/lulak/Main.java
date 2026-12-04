package com.lulak;

import com.lulak.adapter.RegistryAdapter;
import com.lulak.adapter.RegistryTarget;
import com.lulak.builder.CarBuilder;
import com.lulak.chain.CarConfigurationHandler;
import com.lulak.chain.ConfigurationCheckHandler;
import com.lulak.chain.OwnerValidationHandler;
import com.lulak.command.Command;
import com.lulak.command.CommandExecutor;
import com.lulak.command.RegisterCarCommand;
import com.lulak.decorator.PremiumAudioDecorator;
import com.lulak.decorator.SportSpoilerDecorator;
import com.lulak.external.OldRegistrySystem;
import com.lulak.factory.CarPartsFactory;
import com.lulak.factory.OffRoadFactory;
import com.lulak.factory.SportCarFactory;
import com.lulak.memento.ConfigurationHistory;
import com.lulak.memento.ConfigurationOriginator;
import com.lulak.model.Car;
import com.lulak.model.CarComponent;
import com.lulak.observer.CarEventPublisher;
import com.lulak.observer.ConsoleAuditListener;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        CarEventPublisher eventPublisher = new CarEventPublisher();
        eventPublisher.subscribe(new ConsoleAuditListener());

        System.out.println("=== Vítejte v konfigurátoru vozidel ===");
        System.out.println("Vyberte si řadu vozu");
        System.out.println("1 - Sportovní řada");
        System.out.println("2 - Off-road řada");

        int choice = scanner.nextInt();
        scanner.nextLine();

        CarPartsFactory factory;
        String modelName;

        if(choice == 1){
            factory = new SportCarFactory();
            modelName = "Sport Edition";
        }else{
            factory = new OffRoadFactory();
            modelName = "Adventure 4x4";
        }

        var engine = factory.createEngine();
        var suspension = factory.createSuspension();

        System.out.println("Zadejte barvu vozu: ");
        String color = scanner.nextLine();

        System.out.println("Přejete si GPS navigaci? (ano/ne): ");
        boolean gps = scanner.nextLine().equalsIgnoreCase("ano");

        // 1. Sestaveni auta pomoci builderu
        Car car = new CarBuilder()
                .setModelName(modelName)
                .setEngine(engine)
                .setSuspension(suspension)
                .setColor(color)
                .setGpsNavigator(gps)
                .build();

        System.out.println("\nVýsledek vaší konfigurace: ");
        System.out.println(car);

        //2. Využiti decoratoru + mementa pro možnost návratu zpět
        ConfigurationOriginator originator = new ConfigurationOriginator(car);
        ConfigurationHistory history = new ConfigurationHistory();

        System.out.println("Přejete si přikoupit Prémiové Surround Audio (+25 000 Kč)? (ano/ne):");
        if(scanner.nextLine().equalsIgnoreCase("ano")){
            history.save(originator.createMemento());
            originator.setCurrentComponent(new PremiumAudioDecorator(originator.getCurrentComponent()));
            System.out.println("-> Audio úspěšně přidáno.");

            System.out.println("Chcete přidání audia vrátit zpět? (ano/ne):");
            if(scanner.nextLine().equalsIgnoreCase("ano")){
                originator.restore(history.undo());
                System.out.println("-> Vráceno na stav před přidáním audia.");
            }
        }

        System.out.println("Přejete si přikoupit Sportovní spoiler (+15 000 Kč)? (ano/ne):");
        if(scanner.nextLine().equalsIgnoreCase("ano")){
            history.save(originator.createMemento());
            originator.setCurrentComponent(new SportSpoilerDecorator(originator.getCurrentComponent()));
            System.out.println("-> Sportovní spoiler úspěšně přidán.");

            System.out.println("Chcete přidání spoileru vrátit zpět? (ano/ne):");
            if(scanner.nextLine().equalsIgnoreCase("ano")){
                originator.restore(history.undo());
                System.out.println("-> Vráceno na stav před přidáním spoileru.");
            }
        }

        if(history.canUndo()){
            System.out.println("Chcete zrušit veškerou příplatkovou výbavu a vrátit se úplně na začátek? (ano/ne):");
            if(scanner.nextLine().equalsIgnoreCase("ano")){
                originator.restore(history.undoToBeginning());
                System.out.println("-> Vráceno na počáteční konfiguraci bez příplatkové výbavy.");
            }
        }

        CarComponent finalVehicle = originator.getCurrentComponent();
        eventPublisher.notifyListeners("CONFIG_COMPLETED", finalVehicle.getDescription() + " | Cena: " + finalVehicle.getPrice() + " Kč");

        System.out.println("\nFinální specifikace a cena:");
        System.out.println("Popis: " + finalVehicle.getDescription());
        System.out.println("Celková cena: " + finalVehicle.getPrice() + " Kč");

        //3. Vyuziti adapteru, chain of responsibility a commandu - registrace vozidla
        System.out.println("\nPřejete si vůz zaregistrovat na úřadě? (ano/ne)");
        if(scanner.nextLine().equalsIgnoreCase("ano")){
            System.out.println("Zadejte jméno majitele:");
            String owner = scanner.nextLine();

            ConfigurationCheckHandler checkChain = new CarConfigurationHandler();
            checkChain.linkWith(new OwnerValidationHandler());

            OldRegistrySystem oldRegistrySystem = new OldRegistrySystem();
            RegistryTarget registry = new RegistryAdapter(oldRegistrySystem);

            Command registerCommand = new RegisterCarCommand(registry, checkChain, owner, car);
            CommandExecutor executor = new CommandExecutor();

            try {
                executor.runCommand(registerCommand);
                eventPublisher.notifyListeners("CAR_REGISTERED", "Majitel: " + owner + " | Vůz: " + car.getModelName());
            }catch (IllegalArgumentException | IllegalStateException ex){
                System.out.println("Registrace selhala: " + ex.getMessage());
            }
        }

        scanner.close();
    }
}
