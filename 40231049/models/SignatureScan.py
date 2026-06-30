from interfaces.IScanStrategy import IScanStrategy

class SignatureScan(IScanStrategy):
    def scan(self, target_path):
        print(f"Running Signature-based Scan on {target_path}")
        return True
