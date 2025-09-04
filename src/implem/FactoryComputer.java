package implem;

import interfaces.IAssemlyLine;
import interfaces.IProduct;

public class FactoryComputer implements IAssemlyLine {

    private FactoryBody factoryBody = new FactoryBody();
    private FactoryMonitor factoryMonitor = new FactoryMonitor();
    private FactoryPlate factoryPlate = new FactoryPlate();

    @Override
    public IProduct assemblyProduct(IProduct product) {
        product.installFirstPart(factoryBody.buildProductPart());
        product.installSecondPart(factoryMonitor.buildProductPart());
        product.installThirdPart(factoryPlate.buildProductPart());

        return product;
    }

}