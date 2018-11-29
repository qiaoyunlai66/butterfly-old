<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:output indent="yes"/>
    <xsl:strip-space elements="*"/>
    <xsl:template match="/config">
        <configuration>
            <companyId><xsl:value-of select="coIdForCw" /></companyId>
            <xsl:for-each select="fields">
                <xsl:for-each select="field">
                    <xsl:element name="{@name}">
                        <xsl:value-of select="@value"/>
                    </xsl:element>
                </xsl:for-each>
            </xsl:for-each>
            <xsl:for-each select="questions">
                <ConfigurationQuestions>
                    <xsl:for-each select="question">
                        <ConfigurationQuestion>
                            <xsl:element name="QuestionId">
                                <xsl:value-of select="@id"/>
                            </xsl:element>
                            <xsl:element name="Answer">
                                <xsl:value-of select="@value"/>
                            </xsl:element>
                        </ConfigurationQuestion>
                    </xsl:for-each>
                </ConfigurationQuestions>
            </xsl:for-each>
        </configuration>
    </xsl:template>
</xsl:stylesheet>