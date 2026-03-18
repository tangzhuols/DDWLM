package com.kc.evo.lang.ddwlm.iservices;

/**
 * Utils Service Interface
 */
public interface UtilsService {

    /**
     * Read barcode for outbound
     */
    String readBarcodeOutbound();

    /**
     * Write barcode for outbound
     */
    String writeBarcodeOutbound();

    /**
     * Take status data
     */
    String TakeStatusData();

    /**
     * Other utility methods
     */
}
