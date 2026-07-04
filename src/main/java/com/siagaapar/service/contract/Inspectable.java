package com.siagaapar.service.contract;

public interface Inspectable {
    boolean checkPressure(Double pressureValue);
    boolean checkSeal(boolean sealIntact);
    boolean checkTube(boolean tubeNotRusty);
    boolean checkHose(boolean hoseGood);
}
