<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:template match="/">
        <Ticket>
            <xsl:for-each select= "incident">
                <companyId><xsl:value-of select="externalOrg" /></companyId>
                <Board><xsl:value-of select="boardForCw" /></Board>
                <Source>Alarm</Source>
                <Summary>[FortiSIEM] <xsl:value-of select="sumForCw" /> </Summary>
                <DetailNotes>
                    <TicketNote>
                        <NoteText>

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
                        </NoteText>
                        <IsPartOfDetailDescription>true</IsPartOfDetailDescription>
                        <IsPartOfInternalAnalysis>false</IsPartOfInternalAnalysis>
                        <IsPartOfResolution>false</IsPartOfResolution>
                    </TicketNote>
                </DetailNotes>
                <InternalAnalysisNotes>
                    <TicketNote>
                        <NoteText><xsl:value-of select="ruleDesc" /></NoteText>
                        <IsPartOfDetailDescription>false</IsPartOfDetailDescription>
                        <IsPartOfInternalAnalysis>true</IsPartOfInternalAnalysis>
                        <IsPartOfResolution>false</IsPartOfResolution>
                    </TicketNote>
                    <xsl:if test = "incidentStatus &gt; 0">
                        <TicketNote>
                            <NoteText>Cleared by <xsl:value-of select="clearedUser" /><xsl:if test = "clearedReason != ''">:<xsl:value-of select="clearedReason" /></xsl:if></NoteText>
                            <IsPartOfDetailDescription>false</IsPartOfDetailDescription>
                            <IsPartOfInternalAnalysis>true</IsPartOfInternalAnalysis>
                            <IsPartOfResolution>false</IsPartOfResolution>
                        </TicketNote>
                    </xsl:if>
                </InternalAnalysisNotes>
                <xsl:if test = "severity &gt; 6">
                    <Severity>High</Severity>
                    <Impact>High</Impact>
                </xsl:if>
                <xsl:if test = "severity &gt; 3 and severity &lt; 7">
                    <Severity>Medium</Severity>
                    <Impact>Medium</Impact>
                </xsl:if>
                <xsl:if test = "severity &gt; 0 and severity &lt; 4">
                    <Severity>Low</Severity>
                    <Impact>Low</Impact>
                </xsl:if>

                <xsl:if test = "exConfForCw != ''">
                    <Configurations>
                        <TicketConfiguration>
                            <Id><xsl:value-of select="exConfForCw" /></Id>
                        </TicketConfiguration>
                    </Configurations>
                </xsl:if>
            </xsl:for-each>
        </Ticket>
    </xsl:template>
</xsl:stylesheet>
