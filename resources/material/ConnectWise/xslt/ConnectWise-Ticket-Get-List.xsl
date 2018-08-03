<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:template match="/query">
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:con="http://connectwise.com">
            <soapenv:Header/>
            <soapenv:Body>
                <con:FindServiceTickets>
                        <con:credentials>
                            <con:CompanyId><xsl:value-of select="domainForCw" /></con:CompanyId>
                            <con:IntegratorLoginId><xsl:value-of select="userForCw" /></con:IntegratorLoginId>
                            <con:IntegratorPassword><xsl:value-of select="passwordForCw" /></con:IntegratorPassword>
                        </con:credentials>
                        <con:conditions>(Summary contains 'AccelOps' OR Summary contains 'FortiSIEM') AND TicketStatus contains 'Close' AND ClosedDate>[<xsl:value-of select="timeForCw" />]</con:conditions>
                        <con:limit>10000</con:limit>
                </con:FindServiceTickets>
            </soapenv:Body>
        </soapenv:Envelope>
    </xsl:template>
</xsl:stylesheet>
