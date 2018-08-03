<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:output indent="yes"/>
    <xsl:strip-space elements="*"/>
    <xsl:template match="/config">
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:con="http://connectwise.com">
            <soapenv:Header/>
            <soapenv:Body>
                <con:AddOrUpdateConfiguration>
                    <con:credentials>
                        <con:CompanyId><xsl:value-of select="domainForCw" /></con:CompanyId>
                        <con:IntegratorLoginId><xsl:value-of select="userForCw" /></con:IntegratorLoginId>
                        <con:IntegratorPassword><xsl:value-of select="passwordForCw" /></con:IntegratorPassword>
                    </con:credentials>
                    <con:configuration>
                        <con:Id><xsl:value-of select="idForCw" /></con:Id>
                        <con:CompanyId><xsl:value-of select="coIdForCw" /></con:CompanyId>
                        <xsl:for-each select="fields">
                            <xsl:for-each select="field">
                                <xsl:element name="con:{@name}">
                                    <xsl:value-of select="@value"/>
                                </xsl:element>
                            </xsl:for-each>
                        </xsl:for-each>
                        <xsl:for-each select="questions">
                            <con:ConfigurationQuestions>
                                <xsl:for-each select="question">
                                    <con:ConfigurationQuestion>
                                        <xsl:element name="con:QuestionId">
                                            <xsl:value-of select="@id"/>
                                        </xsl:element>
                                        <xsl:element name="con:Answer">
                                            <xsl:value-of select="@value"/>
                                        </xsl:element>
                                    </con:ConfigurationQuestion>
                                </xsl:for-each>
                            </con:ConfigurationQuestions>
                        </xsl:for-each>
                        <xsl:if test = "vcIdForCw != ''">
                            <con:VendorCompany>
                                <con:Id><xsl:value-of select="vcIdForCw" /></con:Id>
                            </con:VendorCompany>
                        </xsl:if>
                    </con:configuration>
                </con:AddOrUpdateConfiguration>
            </soapenv:Body>
        </soapenv:Envelope>
    </xsl:template>
</xsl:stylesheet>