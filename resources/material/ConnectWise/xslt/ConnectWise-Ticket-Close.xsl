<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:template match="/">
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:con="http://connectwise.com">
            <soapenv:Header/>
            <soapenv:Body>
                <con:AddOrUpdateServiceTicketViaCompanyId>
                    <xsl:for-each select= "incident">
                        <con:credentials>
                            <con:CompanyId><xsl:value-of select="domainForCw" /></con:CompanyId>
                            <con:IntegratorLoginId><xsl:value-of select="userForCw" /></con:IntegratorLoginId>
                            <con:IntegratorPassword><xsl:value-of select="passwordForCw" /></con:IntegratorPassword>
                        </con:credentials>
                        <con:companyId><xsl:value-of select="externalOrg" /></con:companyId>
                        <con:serviceTicket>
                            <con:TicketNumber><xsl:value-of select="externalId" /></con:TicketNumber>
                            <con:StatusName> <xsl:value-of select="stForCw" /> </con:StatusName>
                            <con:Summary><xsl:value-of select="sumForCw" /> </con:Summary>
                            <con:ResolutionNotes>
                                <con:TicketNote>

                                    <xsl:if test = "incidentStatus = 0">
                                        <con:NoteText>Incident still occurring at notification frequency.</con:NoteText>
                                    </xsl:if>
                                    <xsl:if test = "incidentStatus != 0">
                                        <con:NoteText>Cleared by <xsl:value-of select="clearedUser" /><xsl:if test = "clearedReason != ''">:<xsl:value-of select="clearedReason" /></xsl:if></con:NoteText>
                                    </xsl:if>

                                    <con:IsPartOfDetailDescription>false</con:IsPartOfDetailDescription>
                                    <con:IsPartOfInternalAnalysis>true</con:IsPartOfInternalAnalysis>
                                    <con:IsPartOfResolution>false</con:IsPartOfResolution>
                                </con:TicketNote>
                            </con:ResolutionNotes>

                            <xsl:if test = "exConfForCw != ''">
                                <con:Configurations>
                                    <con:TicketConfiguration>
                                        <con:Id><xsl:value-of select="exConfForCw" /></con:Id>
                                    </con:TicketConfiguration>
                                </con:Configurations>
                            </xsl:if>

                        </con:serviceTicket>
                    </xsl:for-each>
                </con:AddOrUpdateServiceTicketViaCompanyId>
            </soapenv:Body>
        </soapenv:Envelope>
    </xsl:template>
</xsl:stylesheet>
