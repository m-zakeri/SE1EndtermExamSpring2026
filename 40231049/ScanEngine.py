class ScanEngine:
    def __init__(self, strategy=None):
        self.strategy = strategy
        self.observers = []

    def set_strategy(self, strategy):
        self.strategy = strategy

    def execute_scan(self, path):
        if self.strategy:
            return self.strategy.scan(path)
        else:
            print("No strategy yet")
            return False

    def add_observer(self, observer):
        self.observers.append(observer)

    def notify_observers(self, event):
        for observer in self.observers:
            observer.update(event)
