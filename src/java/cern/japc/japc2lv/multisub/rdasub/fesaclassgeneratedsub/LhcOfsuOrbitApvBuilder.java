//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import cern.fesa.japc.ofsulhc.bean.OfsulhcOrbitBean;
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.value.Array2D;
//import cern.japc.core.ObjectParameterValue;
//import cern.japc.japc2lv.multisub.rdasub.ApvBuilder;
//
///**
// * This a factory of {@link AcquiredParameterValue} objects for sending them from the JAVA server to a LabVIEW client,
// * exactly for FESA generated devices
// *
// * @author vshaipov
// */
//public class LhcOfsuOrbitApvBuilder implements FesaApvBuildable {
//    @Override
//    public AcquiredParameterValue buildApv(AcquiredParameterValue apv, String propertyName, String fieldName,
//            String url, String selector) {
//        ObjectParameterValue opv = (ObjectParameterValue) apv.getValue();
//        OfsulhcOrbitBean bean = (OfsulhcOrbitBean) opv.getValue();
//        AcquiredParameterValue acqParValue = null;
//        String propertyWihField = propertyName + "#" + fieldName;
//        long acqStamp = bean.getAcqStamp();
//        long cycleStamp = bean.getCycleStamp();
//        if (propertyWihField.equals(OfsulhcOrbitBean.getFillNumber_name())) {
//            Integer fillNumber = bean.getFillNumber();
//            ApvBuilder<Integer> apvBuilder = new ApvBuilder<Integer>();
//            acqParValue = apvBuilder.buildApv(fillNumber, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getEnergy_name())) {
//            Double energy = bean.getEnergy();
//            ApvBuilder<Double> apvBuilder = new ApvBuilder<Double>();
//            acqParValue = apvBuilder.buildApv(energy, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getCycleTime_name())) {
//            Long cycleTime = bean.getCycleTime();
//            ApvBuilder<Long> apvBuilder = new ApvBuilder<Long>();
//            acqParValue = apvBuilder.buildApv(cycleTime, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getOrbitOrigin_name())) {
//            String orbitOrigin = bean.getOrbitOrigin();
//            ApvBuilder<String> apvBuilder = new ApvBuilder<String>();
//            acqParValue = apvBuilder.buildApv(orbitOrigin, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getOrbitInfo_name())) {
//            String orbitInfo = bean.getOrbitInfo();
//            ApvBuilder<String> apvBuilder = new ApvBuilder<String>();
//            acqParValue = apvBuilder.buildApv(orbitInfo, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getUtcTime_s_name())) {
//            Long utsTime_s = bean.getUtcTime_s();
//            ApvBuilder<Long> apvBuilder = new ApvBuilder<Long>();
//            acqParValue = apvBuilder.buildApv(utsTime_s, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getUtcTime_ms_name())) {
//            Long utsTime_ms = bean.getUtcTime_ms();
//            ApvBuilder<Long> apvBuilder = new ApvBuilder<Long>();
//            acqParValue = apvBuilder.buildApv(utsTime_ms, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getPositions_name())) {
//            Array2D positions = bean.getPositions();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(positions, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getPositionErrors_name())) {
//            Array2D positionErrors = bean.getPositionErrors();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(positionErrors, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getBpmErrorRates_name())) {
//            Array2D bpmErrorRates = bean.getBpmErrorRates();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(bpmErrorRates, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getBpmDABTemperatures_name())) {
//            Array2D bpmDABTemperatures = bean.getBpmDABTemperatures();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(bpmDABTemperatures, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getBpmStatuses_name())) {
//            Array2D bpmStatuses = bean.getBpmStatuses();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(bpmStatuses, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getPositionStatistics_name())) {
//            Array2D positionStatistics = bean.getPositionStatistics();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(positionStatistics, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getBpmMask_name())) {
//            Array2D bpmMask = bean.getBpmMask();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(bpmMask, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getNCODs_name())) {
//            int[] nCODs = bean.getNCODs();
//            ApvBuilder<int[]> apvBuilder = new ApvBuilder<int[]>();
//            acqParValue = apvBuilder.buildApv(nCODs, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getCodStatuses_name())) {
//            Array2D codStatuses = bean.getCodStatuses();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(codStatuses, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getCodMask_name())) {
//            Array2D codMask = bean.getCodMask();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(codMask, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getCurrents_name())) {
//            Array2D currents = bean.getCurrents();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(currents, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getReferenceCurrents_name())) {
//            Array2D referenceCurrents = bean.getReferenceCurrents();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(referenceCurrents, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getCurrentErrors_name())) {
//            Array2D currentErrors = bean.getCurrentErrors();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(currentErrors, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getDeflections_name())) {
//            Array2D deflections = bean.getDeflections();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(deflections, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getDeflectionErrors_name())) {
//            Array2D deflectionErrors = bean.getDeflectionErrors();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(deflectionErrors, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getDeflectionStatistics_name())) {
//            Array2D deflectionStatatistics = bean.getDeflectionStatistics();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(deflectionStatatistics, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getOfcDeflections_name())) {
//            Array2D ofcDeflections = bean.getOfcDeflections();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(ofcDeflections, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getOfcDeflectionErrors_name())) {
//            Array2D ofcDeflectionErrors = bean.getOfcDeflectionErrors();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(ofcDeflectionErrors, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getCodFGCTemperatures_name())) {
//            Array2D codFGCTemperatures = bean.getOfcDeflectionErrors();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(codFGCTemperatures, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getFbpmRAWValues_name())) {
//            Array2D fbpmRAWValues = bean.getFbpmRAWValues();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(fbpmRAWValues, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getFbpmIIRErrorRate_name())) {
//            Array2D fbpmIIRErrorRate = bean.getFbpmIIRErrorRate();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(fbpmIIRErrorRate, fieldName, url, selector, acqStamp, cycleStamp);
//        } else if (propertyWihField.equals(OfsulhcOrbitBean.getFbpmBunchCount_name())) {
//            Array2D fbpmBunchCount = bean.getFbpmBunchCount();
//            ApvBuilder<Array2D> apvBuilder = new ApvBuilder<Array2D>();
//            acqParValue = apvBuilder.buildApv(fbpmBunchCount, fieldName, url, selector, acqStamp, cycleStamp);
//        }
//        return acqParValue;
//    }
//}
