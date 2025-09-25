package com.adobe.aem.guides.demo.core.models;
import com.day.cq.wcm.api.Page;

import javax.annotation.Resource;

import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, 
defaultInjectionStrategy = org.apache.sling.models.annotations.DefaultInjectionStrategy.OPTIONAL)
public class ParentExample{


    @ScriptVariable
    private Page page;

    
    public String getPage() {
        return page.getPath();
    }
    @ValueMapValue(name = "jcr:title")
    
}
