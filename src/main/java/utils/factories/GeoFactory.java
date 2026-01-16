package utils.factories;

import objects.Geo;

public class GeoFactory implements ServiceObjectFactory<Geo>{
    @Override
    public Geo getObject() {
        return new Geo();
    }
}
