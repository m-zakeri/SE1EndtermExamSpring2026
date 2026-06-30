from abc import ABC, abstractmethod

class IScanObserver(ABC):
    @abstractmethod
    def update(self, event_data):
        pass
