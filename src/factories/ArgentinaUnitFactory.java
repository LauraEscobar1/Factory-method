package factories;

import processors.ArgentinaRegulationProcessor;
import processors.ProcessingUnit;

public class ArgentinaUnitFactory extends ProcessingUnitFactory {

    public ProcessingUnit createProcessor(){
        return new ArgentinaRegulationProcessor();
    }

} 