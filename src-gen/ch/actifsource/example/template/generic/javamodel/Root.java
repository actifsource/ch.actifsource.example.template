package ch.actifsource.example.template.generic.javamodel;

import ch.actifsource.util.collection.IMultiMapOrdered;
import ch.actifsource.core.dynamic.*;

@edu.umd.cs.findbugs.annotations.SuppressWarnings("EQ_DOESNT_OVERRIDE_EQUALS")
public class Root extends DynamicResource implements IRoot {

  public static final ch.actifsource.core.dynamic.IDynamicResource.IFactory<IRoot> FACTORY = new ch.actifsource.core.dynamic.IDynamicResource.IFactory<IRoot>() {
    
    @Override
    public IRoot create() {
      return new Root();
    }
    
    @Override
    public IRoot create(IDynamicResourceRepository resourceRepository, ch.actifsource.core.Resource resource) {
      return new Root(resourceRepository, resource);
    }
  
  };

  public Root() {
    super(IRoot.TYPE_ID);
  }
  
  public Root(ch.actifsource.core.Resource resource) {
    super(resource, IRoot.TYPE_ID);
  }
  
  public Root(IDynamicResourceRepository resourceRepository, ch.actifsource.core.Resource resource) {
    super(resourceRepository, resource, IRoot.TYPE_ID);
  }

  // attributes
  
  @Override
  public java.lang.String selectName() {
    return _getSingleAttribute(java.lang.String.class, ch.actifsource.core.CorePackage.NamedResource_name);
  }
    
  public void setName(java.lang.String name) {
     _setSingleAttribute(ch.actifsource.core.CorePackage.NamedResource_name, name);
  }

  // relations
  
  @Override
  public java.util.List<? extends ch.actifsource.example.template.generic.javamodel.IA> selectSource() {
    return _getList(ch.actifsource.example.template.generic.javamodel.IA.class, ch.actifsource.example.template.generic.GenericPackage.Root_source);
  }

  public Root setSource(java.util.List<? extends ch.actifsource.example.template.generic.javamodel.IA> source) {
    _setList(ch.actifsource.example.template.generic.GenericPackage.Root_source, source);
    return this;
  }
    
  @Override
  public java.util.List<? extends ch.actifsource.example.template.generic.javamodel.IA> selectTarget() {
    return _getList(ch.actifsource.example.template.generic.javamodel.IA.class, ch.actifsource.example.template.generic.GenericPackage.Root_target);
  }

  public Root setTarget(java.util.List<? extends ch.actifsource.example.template.generic.javamodel.IA> target) {
    _setList(ch.actifsource.example.template.generic.GenericPackage.Root_target, target);
    return this;
  }
    
  @Override
  public ch.actifsource.core.javamodel.IClass selectTypeOf() {
    return _getSingle(ch.actifsource.core.javamodel.IClass.class, ch.actifsource.core.CorePackage.Resource_typeOf);
  }

  public Root setTypeOf(ch.actifsource.core.javamodel.IClass typeOf) {
    _setSingle(ch.actifsource.core.CorePackage.Resource_typeOf, typeOf);
    return this;
  }
    
  // accept property value visitor
  @Override
  public void accept(IPropertyValueVisitor visitor) {
    // attributes
    _acceptSingleAttribute(java.lang.String.class, ch.actifsource.core.CorePackage.NamedResource_name, visitor);
    // relations
    _acceptList(ch.actifsource.example.template.generic.javamodel.IA.class, ch.actifsource.example.template.generic.GenericPackage.Root_source, visitor);
    _acceptList(ch.actifsource.example.template.generic.javamodel.IA.class, ch.actifsource.example.template.generic.GenericPackage.Root_target, visitor);
    _acceptSingle(ch.actifsource.core.javamodel.IClass.class, ch.actifsource.core.CorePackage.Resource_typeOf, visitor);
  }

  // toMeRelations
  
  public static ch.actifsource.example.template.generic.javamodel.IRoot selectToMeSource(ch.actifsource.example.template.generic.javamodel.IA object) {
    return _getToMeSingle(object.getRepository(), ch.actifsource.example.template.generic.javamodel.IRoot.class, ch.actifsource.example.template.generic.GenericPackage.Root_source, object.getResource());
  }
  
  public static ch.actifsource.example.template.generic.javamodel.IRoot selectToMeTarget(ch.actifsource.example.template.generic.javamodel.IA object) {
    return _getToMeSingle(object.getRepository(), ch.actifsource.example.template.generic.javamodel.IRoot.class, ch.actifsource.example.template.generic.GenericPackage.Root_target, object.getResource());
  }
  
}
/* Actifsource ID=[4d723cb5-db37-11de-82b8-17be2e034a3b,3ed61e48-993d-11f0-8cbf-ad5498e28568,RzRmO+D1/JAqF9NnKb7kMZcz69U=] */
