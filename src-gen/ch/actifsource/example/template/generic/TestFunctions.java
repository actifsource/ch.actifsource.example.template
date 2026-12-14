package ch.actifsource.example.template.generic;

import ch.actifsource.util.Assert;
import java.util.List;
import ch.actifsource.core.dynamic.DynamicResourceUtil;
import ch.actifsource.core.dynamic.IDynamicResourceExtension;
import ch.actifsource.core.dynamic.IDynamicResourceExtensionJavaImpl;
import ch.actifsource.core.selector.typesystem.JavaFunctionUtil;

/* Begin Protected Region [[3ed61e50-993d-11f0-8cbf-ad5498e28568,imports]] */

/* End Protected Region   [[3ed61e50-993d-11f0-8cbf-ad5498e28568,imports]] */

public class TestFunctions {

  /* Begin Protected Region [[3ed61e50-993d-11f0-8cbf-ad5498e28568]] */
  
  /* End Protected Region   [[3ed61e50-993d-11f0-8cbf-ad5498e28568]] */


  public static interface IAFunctions extends IDynamicResourceExtension {

    @IDynamicResourceExtension.MethodId("7e89616d-993e-11f0-8cbf-ad5498e28568")
    public java.lang.String sourceTargetEntry(final ch.actifsource.example.template.generic.javamodel.IA target);

  }
  
  public static interface IAFunctionsImpl extends IDynamicResourceExtensionJavaImpl {
    
  }
  
  public static class AFunctionsImpl implements IAFunctionsImpl {

    public static final IAFunctionsImpl INSTANCE = new AFunctionsImpl();

    private AFunctionsImpl() {}

  }
  
  public static class AFunctions {

    private AFunctions() {}

  }

}

/* Actifsource ID=[5349246f-db37-11de-82b8-17be2e034a3b,3ed61e50-993d-11f0-8cbf-ad5498e28568,nFcg2YTUVvnjD149mjUweMGxnh8=] */
