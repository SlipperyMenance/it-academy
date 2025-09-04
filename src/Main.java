import implem.Computer;
import implem.FactoryComputer;
import interfaces.IAssemlyLine;

public class Main {
    public static void main(String[] args) {

        IAssemlyLine computerFactory = new FactoryComputer();
        computerFactory.assemblyProduct(new Computer());
    }
}