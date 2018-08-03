<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:template match="/">
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:con="http://connectwise.com">
            <soapenv:Header/>
            <soapenv:Body>
                <con:AddServiceTicketViaCompanyId>
                    <xsl:for-each select= "incident">
                    <con:credentials>
                       <con:CompanyId><xsl:value-of select="domainForCw" /></con:CompanyId>
                       <con:IntegratorLoginId><xsl:value-of select="userForCw" /></con:IntegratorLoginId>
                       <con:IntegratorPassword><xsl:value-of select="passwordForCw" /></con:IntegratorPassword>
                    </con:credentials>
                        <con:companyId><xsl:value-of select="externalOrg" /></con:companyId>
                        <con:serviceTicket>
                           <con:Board><xsl:value-of select="boardForCw" /></con:Board>
                           <con:Source>Alarm</con:Source>
                           <con:Summary>[FortiSIEM] <xsl:value-of select="sumForCw" /> </con:Summary>
                           <con:DetailNotes>
                              <con:TicketNote>
                                  <con:NoteText>
                                  
                                  <xsl:choose>
                                    <xsl:when test = "intergrationComments != ''">
                                        <xsl:value-of select="intergrationComments"/>
                                    </xsl:when>
                                    <xsl:otherwise>
                                      <xsl:value-of select="ruleName" /> on <xsl:choose>
                                          <xsl:when test="incidentTarget != ''">
                                              <xsl:value-of select="incidentTarget" />
                                          </xsl:when>
                                          <xsl:otherwise>
                                              <xsl:value-of select="incidentSrc" />
                                          </xsl:otherwise>
                                      </xsl:choose> Additional details: <xsl:value-of select="incidentDetail" />, Incident ID: <xsl:value-of select="incidentId" />, Upload from: <xsl:value-of select="src" />, First Seen Time on upload server: <xsl:value-of select="formatedFirstSeenTime" />
                                  </xsl:otherwise>
                                  </xsl:choose>
                                  </con:NoteText>
                                 <con:IsPartOfDetailDescription>true</con:IsPartOfDetailDescription>
                                 <con:IsPartOfInternalAnalysis>false</con:IsPartOfInternalAnalysis>
                                 <con:IsPartOfResolution>false</con:IsPartOfResolution>
                              </con:TicketNote>
                           </con:DetailNotes>
                           <con:InternalAnalysisNotes>
                               <con:TicketNote>
                                   <con:NoteText><xsl:value-of select="ruleDesc" /></con:NoteText>
                                   <con:IsPartOfDetailDescription>false</con:IsPartOfDetailDescription>
                                   <con:IsPartOfInternalAnalysis>true</con:IsPartOfInternalAnalysis>
                                   <con:IsPartOfResolution>false</con:IsPartOfResolution>
                               </con:TicketNote>
                               <xsl:if test = "incidentStatus &gt; 0">
                               <con:TicketNote>
                                   <con:NoteText>Cleared by <xsl:value-of select="clearedUser" /><xsl:if test = "clearedReason != ''">:<xsl:value-of select="clearedReason" /></xsl:if></con:NoteText>
                                   <con:IsPartOfDetailDescription>false</con:IsPartOfDetailDescription>
                                   <con:IsPartOfInternalAnalysis>true</con:IsPartOfInternalAnalysis>
                                   <con:IsPartOfResolution>false</con:IsPartOfResolution>
                               </con:TicketNote>
                               </xsl:if>
                           </con:InternalAnalysisNotes>
                            <xsl:if test = "severity &gt; 6">
                                <con:Severity>High</con:Severity>
                                <con:Impact>High</con:Impact>
                            </xsl:if>
                            <xsl:if test = "severity &gt; 3 and severity &lt; 7">
                                <con:Severity>Medium</con:Severity>
                                <con:Impact>Medium</con:Impact>                            
                            </xsl:if>
                            <xsl:if test = "severity &gt; 0 and severity &lt; 4">
                                <con:Severity>Low</con:Severity>
                                <con:Impact>Low</con:Impact>
                            </xsl:if>
                            
                            <xsl:if test = "exConfForCw != ''">
                            <con:Configurations>
                                <con:TicketConfiguration>
                                    <con:Id><xsl:value-of select="exConfForCw" /></con:Id>
                                </con:TicketConfiguration>
                            </con:Configurations>
                            </xsl:if>
                            
                        </con:serviceTicket>
                    </xsl:for-each>                    
                </con:AddServiceTicketViaCompanyId>
            </soapenv:Body>
         </soapenv:Envelope>
    </xsl:template>
</xsl:stylesheet>
