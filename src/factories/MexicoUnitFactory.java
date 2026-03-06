package factories;

import processors.MexicoRegulationProcessor;
import processors.ProcessingUnit;

public class MexicoUnitFactory extends ProcessingUnitFactory {

    public ProcessingUnit createProcessor(){
        return new MexicoRegulationProcessor();
    }

}