package factories;

import processors.ColombiaRegulationProcessor;
import processors.ProcessingUnit;

public class ColombiaUnitFactory extends ProcessingUnitFactory {

    public ProcessingUnit createProcessor(){
        return new ColombiaRegulationProcessor();
    }

}