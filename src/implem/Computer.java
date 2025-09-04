package implem;

import interfaces.IProduct;
import interfaces.IProductPart;

public class Computer implements IProduct {

    private IProductPart body;
    private IProductPart monitor;
    private IProductPart plate;

    @Override
    public void installFirstPart(IProductPart body) {
        this.body = body;
        System.out.println("Body installed");
    }

    @Override
    public void installSecondPart(IProductPart monitor) {
        this.monitor = monitor;
        System.out.println("Monitor installed");
    }

    @Override
    public void installThirdPart(IProductPart plate) {
        this.plate = plate;
        System.out.println("Plate installed");
    }
}
