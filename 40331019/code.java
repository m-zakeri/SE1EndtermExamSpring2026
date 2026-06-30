interface ClientState {
    void handle(Client client);
}

class IdleState implements ClientState {
    @Override
    public void handle(Client client) {
        System.out.println("[State] System is Idle.");
    }
}

class ScanningState implements ClientState {
    @Override
    public void handle(Client client) {
        System.out.println("[State] System is Scanning...");
    }
}

class ThreatDetectedState implements ClientState {
    @Override
    public void handle(Client client) {
        System.out.println("[State] Threat Detected!");
    }
}

class Client {
    private ClientState currentState;

    public Client() {
        this.currentState = new IdleState(); 
    }

    public void setState(ClientState state) {
        this.currentState = state;
    }
    
    public void requestHandle() {
        if(currentState != null) {
            currentState.handle(this);
        }
    }
}


interface ScanFilter {
    boolean executeScan(String file);
}

class SignatureFilter implements ScanFilter {
    @Override
    public boolean executeScan(String file) {
        System.out.println("Running Signature Filter on: " + file);
        return !file.contains("Virus"); 
    }
}

class BehavioralFilter implements ScanFilter {
    @Override
    public boolean executeScan(String file) {
        System.out.println("Running Behavioral Filter on: " + file);
        return !file.contains("Suspicious");
    }
}

class FilterFactory {
    public ScanFilter createFilter(String type) {
        if (type.equalsIgnoreCase("SIGNATURE")) {
            return new SignatureFilter();
        } else if (type.equalsIgnoreCase("BEHAVIORAL")) {
            return new BehavioralFilter();
        }
        return null;
    }
}


class QuarantineManager {
    public void isolate(String file) {
        System.out.println("[Quarantine] Isolating file: " + file);
    }
}


class AntivirusFacade {
    private FilterFactory filterFactory;
    private Client client;
    private QuarantineManager quarantineManager;

    public AntivirusFacade() {
        this.filterFactory = new FilterFactory();
        this.client = new Client();
        this.quarantineManager = new QuarantineManager();
    }

    public void startSystemScan(String path) {
        System.out.println("--- Starting Scan for path: " + path + " ---");
        client.setState(new ScanningState());
        client.requestHandle();

        ScanFilter sigFilter = filterFactory.createFilter("SIGNATURE");
        ScanFilter behFilter = filterFactory.createFilter("BEHAVIORAL");

        boolean isSafe = sigFilter.executeScan(path) && behFilter.executeScan(path);

        if (!isSafe) {
            handleThreat(path);
        } else {
            System.out.println("Path is clean.");
            client.setState(new IdleState());
            client.requestHandle();
        }
    }

    public void handleThreat(String file) {
        client.setState(new ThreatDetectedState());
        client.requestHandle();
        quarantineManager.isolate(file);
        
        client.setState(new IdleState());
    }
}


class AntivirusUI {
    private AntivirusFacade facade;

    public AntivirusUI() {
        this.facade = new AntivirusFacade();
    }

    public void scanRequest(String path) {
        System.out.println("UI: Scan requested by user.");
        facade.startSystemScan(path);
    }

    public void ShowStatus() {
        System.out.println("UI: Displaying current system status to user.");
    }
}


public class Main {
    public static void main(String[] args) {
        AntivirusUI ui = new AntivirusUI();
        
        ui.ShowStatus();
        System.out.println();
        
        ui.scanRequest("C:/Windows/System32/clean_file.dll");
        System.out.println();
        
        ui.scanRequest("C:/Downloads/Suspicious_Virus.exe");
    }
}
