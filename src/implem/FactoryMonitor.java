package implem;

import interfaces.ILineStep;
import interfaces.IProductPart;

public class FactoryMonitor implements ILineStep {

    public IProductPart buildProductPart(){
        System.out.println("___");
        System.out.println("Build monitor");
        return new Monitor();
    }


}
