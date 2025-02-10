
public class General {
	
	
	
	public static void main(String args[]){
		
		String name = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?><namessage><hdr><opReqId>PROV_EQPT_SHELF_10_1</opReqId><opRole>REQ</opRole><opName>EquipMgr_I_provisionEquipment_dsc</opName><opReqTime>__REQ_TIME__</opReqTime></hdr><EquipMgr_I_provisionEquipment_dscrqst><req><eqp><equipment><ncName>EML_103_SNA</ncName><neName>37</neName><ehName>/shelf=2</ehName><equipmentName>1</equipmentName></equipment><userLabel/><owner /><nativeName>SHELF-2</nativeName><alarmReportingIndicator>true</alarmReportingIndicator><serviceState>OUT_OF_SERVICE</serviceState><expectedEquipmentObjectType>UNV32</expectedEquipmentObjectType><installedEquipmentObjectType /><installedPartNumber /><installedVersion /><installedSerialNumber /><additionalInfo /></eqp></req></EquipMgr_I_provisionEquipment_dscrqst></namessage>";
		
		String returnval = "";
		
		 if(name.contains("EquipMgr_I_provisionEquipment_dscrqst"))
			 returnval = getEhNameFromXosReq(name);
			 
		System.out.println(" returnval ##  " + returnval);
	}
	
    private static String getEhNameFromXosReq(String xosMsg) {
    	
	if(xosMsg != null){
		if(xosMsg.contains("<ehName>")){
			return getValue("<ehName>", "</ehName>", xosMsg);
		} else {
			return null;
		}
	} else {
		return null;
	}
}
    
	private static String getValue(String startTag, String endTag, String xosMsg) {
		int startIndex = xosMsg.indexOf(startTag);
		int endIndex = xosMsg.indexOf(endTag);

		String val = xosMsg.substring(startIndex + startTag.length(), endIndex);
		return val;
	}

}
