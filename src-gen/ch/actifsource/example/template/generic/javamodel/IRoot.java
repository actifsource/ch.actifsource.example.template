package ch.actifsource.example.template.generic.javamodel;

import ch.actifsource.util.collection.IMultiMapOrdered;

public interface IRoot extends ch.actifsource.core.javamodel.INamedResource {

  public static final ch.actifsource.core.INode TYPE_ID = new ch.actifsource.core.Resource("3ed61e48-993d-11f0-8cbf-ad5498e28568");
  
  // relations
  
  public java.util.List<? extends ch.actifsource.example.template.generic.javamodel.IA> selectSource();
  
  public java.util.List<? extends ch.actifsource.example.template.generic.javamodel.IA> selectTarget();
  
}

/* Actifsource ID=[3ca9f967-db37-11de-82b8-17be2e034a3b,3ed61e48-993d-11f0-8cbf-ad5498e28568,z8IFCT0MlNyUux1b97HsYdyTfIg=] */
