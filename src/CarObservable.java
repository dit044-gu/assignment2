//Car implement this as observer pattern in the model
public interface CarObservable {
    void addObserver(CarObserver o);

    void removeObserver(CarObserver o);

    default void notifyObservers() {
    }

}
