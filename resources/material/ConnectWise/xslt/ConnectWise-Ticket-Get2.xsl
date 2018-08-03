<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:template match="/">
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:con="http://connectwise.com">
            <soapenv:Header/>
            <soapenv:Body>
                <con:GetServiceTicket>
                    <xsl:for-each select= "incident">
                        <con:credentials>
                            <con:CompanyId><xsl:value-of select="domainForCw" /></con:CompanyId>
                            <con:IntegratorLoginId><xsl:value-of select="userForCw" /></con:IntegratorLoginId>
                            <con:IntegratorPassword><xsl:value-of select="passwordForCw" /></con:IntegratorPassword>
                        </con:credentials>
                        <con:ticketNumber>
                            <xsl:value-of select="externalId"/>
                        </con:ticketNumber>
                    </xsl:for-each>
                </con:GetServiceTicket>
            </soapenv:Body>
        </soapenv:Envelope>
    </xsl:template>
</xsl:stylesheet>
