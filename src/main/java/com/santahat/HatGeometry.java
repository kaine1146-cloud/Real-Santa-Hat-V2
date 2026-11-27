package com.santahat;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
public final class HatGeometry {
 public static ModelPart create(float age, float speed) {
  MeshDefinition mesh = new MeshDefinition();
  PartDefinition root = mesh.getRoot();
  root.addOrReplaceChild("trim", CubeListBuilder.create().texOffs(0,0).addBox(-4.8F,-9.6F,-4.8F,9.6F,2F,9.6F), PartPose.ZERO);
  root.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0,24).addBox(-4.3F,-12F,-4.3F,8.6F,3F,8.6F).texOffs(0,24).addBox(-3.2F,-14.5F,-3.2F,7F,3F,7F).texOffs(0,24).addBox(-1.5F,-16F,-2.5F,6F,2F,5F), PartPose.ZERO);
  PartDefinition tip = root.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(0,24).addBox(0,-1,-1.7F,4,3,3.4F).texOffs(0,24).addBox(3,0,-1.3F,2,3,2.6F), PartPose.offset(3,-15,0));
  tip.addOrReplaceChild("pom", CubeListBuilder.create().texOffs(0,0).addBox(-1.5F,-1,-1.5F,3,3,3), PartPose.offset(4,2,0));
  ModelPart part = LayerDefinition.create(mesh,64,64).bakeRoot();
  float swing = (float)Math.sin(age * 0.45F) * (0.04F + Math.min(1F,Math.abs(speed))*0.24F);
  part.getChild("tip").zRot = swing;
  part.getChild("tip").getChild("pom").zRot = -swing*1.6F;
  return part;
 }
}
