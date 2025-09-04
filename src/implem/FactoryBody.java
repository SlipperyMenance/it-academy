package implem;

import interfaces.ILineStep;
import interfaces.IProductPart;

public class FactoryBody implements ILineStep {

    public IProductPart buildProductPart() {
        System.out.println("___");
        System.out.println("Build body");
        return new Body();
    }
}
