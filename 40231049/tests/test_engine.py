from models.BehavioralScan import BehavioralScan
from ScanEngine import ScanEngine

def test_scan_functionality():
    
    strategy = BehavioralScan()
    engine = ScanEngine(strategy)
    result = engine.execute_scan("test_file.txt")
    assert result == True
