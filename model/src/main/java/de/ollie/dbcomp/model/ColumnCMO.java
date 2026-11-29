package de.ollie.dbcomp.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * A comparison model object for column of a table.
 * 
 * @author ollie (04.07.2020)
 *
 */
@Accessors(chain = true)
@Data
public class ColumnCMO {

	private Boolean autoIncrement;
	private String name;
	private boolean nullable = true;
	private TypeCMO type;
	private String domainName;

	private ColumnCMO() {
		super();
	}

	public static ColumnCMO of(String name, TypeCMO type, String domainName, Boolean autoIncrement, Boolean nullable) {
		return new ColumnCMO().setAutoIncrement(autoIncrement).setDomainName(domainName).setName(name)
				.setNullable(nullable != null && !nullable ? false : true).setType(type);
	}

}