package de.qwatrum.basketball.client.entity;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class BasketballModel extends EntityModel<BasketballRenderState> {

    private final ModelPart bone;

    public BasketballModel(ModelPart root) {
        super(root);
        this.bone = root.getChild("bone");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-21.0F, -26.0F, -4.0F, 25.0F, 25.0F, 25.0F, new CubeDeformation(0.0F))
                .texOffs(0, 50).addBox(-20.0F, -25.0F, 21.0F, 23.0F, 23.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 74).addBox(-20.0F, -25.0F, -5.0F, 23.0F, 23.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 24.0F, -8.0F));

        PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(96, 74).addBox(-11.5F, -11.5F, -0.5F, 23.0F, 23.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, -0.5F, 8.5F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(96, 50).addBox(-11.5F, -5.5F, -0.5F, 23.0F, 23.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, -26.5F, 14.5F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(48, 50).addBox(-11.5F, -11.5F, -0.5F, 23.0F, 23.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -13.5F, 8.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 74).addBox(-11.5F, -11.5F, 0.5F, 23.0F, 23.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.5F, -13.5F, 8.5F, 0.0F, -1.5708F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    @Override
    public void setupAnim(BasketballRenderState state) {

    }


}
