package implem;

import interfaces.ILineStep;
import interfaces.IProductPart;

public class FactoryPlate implements ILineStep {

    public IProductPart buildProductPart(){
        System.out.println("___");
        System.out.println("Build plate");
        return new Plate();
    }


}
