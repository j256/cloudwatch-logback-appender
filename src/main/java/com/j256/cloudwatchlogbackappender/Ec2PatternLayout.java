package com.j256.cloudwatchlogbackappender;

import ch.qos.logback.classic.PatternLayout;

/**
 * Extension of the pattern layout which handles some replacements specific to EC2. It replaces "%instance",
 * "%instanceName", and "%in" with the instance name. It also replaces "%instanceId" and "%iid" with the instance-id.
 * 
 * @author graywatson
 */
public class Ec2PatternLayout extends PatternLayout {

	{
		getInstanceConverterMap().put("instance", InstanceNameConverter::new);
		getInstanceConverterMap().put("instanceName", InstanceNameConverter::new);
		getInstanceConverterMap().put("in", InstanceNameConverter::new);
		getInstanceConverterMap().put("instanceId", InstanceIdConverter::new);
		getInstanceConverterMap().put("iid", InstanceIdConverter::new);
		getInstanceConverterMap().put("taskId", TaskIdConverter::new);
		getInstanceConverterMap().put("uuid", UuidConverter::new);
		getInstanceConverterMap().put("hostName", HostNameConverter::new);
		getInstanceConverterMap().put("host", HostNameConverter::new);
		getInstanceConverterMap().put("hostAddress", HostAddressConverter::new);
		getInstanceConverterMap().put("address", HostAddressConverter::new);
		getInstanceConverterMap().put("addr", HostAddressConverter::new);
		getInstanceConverterMap().put("systemProperty", SystemPropertyConverter::new);
		getInstanceConverterMap().put("property", SystemPropertyConverter::new);
		getInstanceConverterMap().put("prop", SystemPropertyConverter::new);
		getInstanceConverterMap().put("systemEnviron", SystemEnvironConverter::new);
		getInstanceConverterMap().put("environ", SystemEnvironConverter::new);
		getInstanceConverterMap().put("env", SystemEnvironConverter::new);
	}
}
