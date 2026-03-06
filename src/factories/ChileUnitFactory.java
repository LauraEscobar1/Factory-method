package factories;

import processors.ChileRegulationProcessor;
import processors.ProcessingUnit;

public class ChileUnitFactory extends ProcessingUnitFactory {

    public ProcessingUnit createProcessor(){
        return new ChileRegulationProcessor();
    }

}