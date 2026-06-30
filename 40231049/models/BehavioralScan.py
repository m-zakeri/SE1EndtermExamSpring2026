from interfaces.IScanStrategy import IScanStrategy

class BehavioralScan(IScanStrategy):
    def scan(self, target_path):
        print(f"Behavioral Scan on {target_path}")
        return True
