package net.delroy.battle_blocks.entity.client;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class BasicCat<T extends Entity> extends HierarchicalModel<T> {

	private final ModelPart Cat;
	private final ModelPart body;
	private final ModelPart Wholeface;
	private final ModelPart face;
	private final ModelPart Midbody;
	private final ModelPart Mainbody;
	private final ModelPart bottombelly;
	private final ModelPart rightsidelump;
	private final ModelPart leftsidelump;
	private final ModelPart topofbody;
	private final ModelPart Lumpsovereyes;
	private final ModelPart Midbody2;
	private final ModelPart tail;
	private final ModelPart Backneartail;
	private final ModelPart neartail;
	private final ModelPart tailnearback;
	private final ModelPart tailbackpart;
	private final ModelPart tail2;
	private final ModelPart EARs;
	private final ModelPart Rightear;
	private final ModelPart Leftear;
	private final ModelPart Paws;
	private final ModelPart Front_Left_Paw;
	private final ModelPart caws_1;
	private final ModelPart MIddleleftclaw;
	private final ModelPart RightClaw_leftpaw;
	private final ModelPart Left_Claw_Left_paw;
	private final ModelPart rontleftpaw;
	private final ModelPart paw2;
	private final ModelPart PawRIghtFootFRont;
	private final ModelPart Caws_Front_Right;
	private final ModelPart Left_claw_Front;
	private final ModelPart Right_claw_Front;
	private final ModelPart Middle_claw_Front;
	private final ModelPart paw3;
	private final ModelPart caws_3;
	private final ModelPart Right_claw_Back_Left;
	private final ModelPart Middle_Claw_Back_Left;
	private final ModelPart Left_Claw_Back_left;
	private final ModelPart Paw_Back_Left_Foot;
	private final ModelPart paw4;
	private final ModelPart Paw_Back_RIght;
	private final ModelPart Caws_Right_Paw;
	private final ModelPart Right_claw_Back_Right2;
	private final ModelPart Left_Claw_Back_right;
	private final ModelPart Middle_Claw_Back_right;
	private final ModelPart bb_main;

	public BasicCat (ModelPart root) {
		this.Cat = root.getChild("Cat");
		this.body = this.Cat.getChild("body");
		this.Wholeface = this.body.getChild("Wholeface");
		this.face = this.Wholeface.getChild("face");
		this.Midbody = this.Wholeface.getChild("Midbody");
		this.Mainbody = this.Midbody.getChild("Mainbody");
		this.bottombelly = this.Midbody.getChild("bottombelly");
		this.rightsidelump = this.Midbody.getChild("rightsidelump");
		this.leftsidelump = this.Midbody.getChild("leftsidelump");
		this.topofbody = this.Midbody.getChild("topofbody");
		this.Lumpsovereyes = this.Midbody.getChild("Lumpsovereyes");
		this.Midbody2 = this.Midbody.getChild("Midbody2");
		this.tail = this.Wholeface.getChild("tail");
		this.Backneartail = this.tail.getChild("Backneartail");
		this.neartail = this.tail.getChild("neartail");
		this.tailnearback = this.tail.getChild("tailnearback");
		this.tailbackpart = this.tailnearback.getChild("tailbackpart");
		this.tail2 = this.tailnearback.getChild("tail2");
		this.EARs = this.body.getChild("EARs");
		this.Rightear = this.EARs.getChild("Rightear");
		this.Leftear = this.EARs.getChild("Leftear");
		this.Paws = this.body.getChild("Paws");
		this.Front_Left_Paw = this.Paws.getChild("Front_Left_Paw");
		this.caws_1 = this.Front_Left_Paw.getChild("caws_1");
		this.MIddleleftclaw = this.caws_1.getChild("MIddleleftclaw");
		this.RightClaw_leftpaw = this.caws_1.getChild("RightClaw_leftpaw");
		this.Left_Claw_Left_paw = this.caws_1.getChild("Left_Claw_Left_paw");
		this.rontleftpaw = this.Front_Left_Paw.getChild("rontleftpaw");
		this.paw2 = this.Paws.getChild("paw2");
		this.PawRIghtFootFRont = this.paw2.getChild("PawRIghtFootFRont");
		this.Caws_Front_Right = this.paw2.getChild("Caws_Front_Right");
		this.Left_claw_Front = this.Caws_Front_Right.getChild("Left_claw_Front");
		this.Right_claw_Front = this.Caws_Front_Right.getChild("Right_claw_Front");
		this.Middle_claw_Front = this.Caws_Front_Right.getChild("Middle_claw_Front");
		this.paw3 = this.Paws.getChild("paw3");
		this.caws_3 = this.paw3.getChild("caws_3");
		this.Right_claw_Back_Left = this.caws_3.getChild("Right_claw_Back_Left");
		this.Middle_Claw_Back_Left = this.caws_3.getChild("Middle_Claw_Back_Left");
		this.Left_Claw_Back_left = this.caws_3.getChild("Left_Claw_Back_left");
		this.Paw_Back_Left_Foot = this.paw3.getChild("Paw_Back_Left_Foot");
		this.paw4 = this.Paws.getChild("paw4");
		this.Paw_Back_RIght = this.paw4.getChild("Paw_Back_RIght");
		this.Caws_Right_Paw = this.paw4.getChild("Caws_Right_Paw");
		this.Right_claw_Back_Right2 = this.Caws_Right_Paw.getChild("Right_claw_Back_Right2");
		this.Left_Claw_Back_right = this.Caws_Right_Paw.getChild("Left_Claw_Back_right");
		this.Middle_Claw_Back_right = this.Caws_Right_Paw.getChild("Middle_Claw_Back_right");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Cat = partdefinition.addOrReplaceChild("Cat", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = Cat.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Wholeface = body.addOrReplaceChild("Wholeface", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition face = Wholeface.addOrReplaceChild("face", CubeListBuilder.create().texOffs(68, 0).addBox(-1.0F, -5.8487F, -5.8728F, 10.0F, 9.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -7.0F, -1.0F));

		PartDefinition Midbody = Wholeface.addOrReplaceChild("Midbody", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition Mainbody = Midbody.addOrReplaceChild("Mainbody", CubeListBuilder.create().texOffs(0, 26).addBox(-7.0F, -13.0F, -9.0F, 16.0F, 9.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition bottombelly = Midbody.addOrReplaceChild("bottombelly", CubeListBuilder.create().texOffs(58, 69).addBox(-2.0F, -8.0F, -10.0F, 14.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 12.0F, 4.0F));

		PartDefinition rightsidelump = Midbody.addOrReplaceChild("rightsidelump", CubeListBuilder.create().texOffs(-5, 1).addBox(-7.0F, -2.0F, 0.0F, 16.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -8.0F));

		PartDefinition leftsidelump = Midbody.addOrReplaceChild("leftsidelump", CubeListBuilder.create().texOffs(-13, 1).addBox(-8.0F, -2.0F, -1.0F, 16.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -4.0F, 8.0F));

		PartDefinition topofbody = Midbody.addOrReplaceChild("topofbody", CubeListBuilder.create().texOffs(65, 34).addBox(-3.0F, -9.0F, -9.0F, 16.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 2.0F, 2.0F));

		PartDefinition Lumpsovereyes = Midbody.addOrReplaceChild("Lumpsovereyes", CubeListBuilder.create().texOffs(57, 52).addBox(-3.0F, -9.0F, -10.0F, 18.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 3.0F, 3.0F));

		PartDefinition Midbody2 = Midbody.addOrReplaceChild("Midbody2", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -5.0086F, -7.6074F, 18.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition tail = Wholeface.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(12.0F, -10.0F, -1.0F));

		PartDefinition Backneartail = tail.addOrReplaceChild("Backneartail", CubeListBuilder.create().texOffs(8, 80).addBox(11.0F, -9.0F, -10.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-14.0F, 6.0F, 4.0F));

		PartDefinition neartail = tail.addOrReplaceChild("neartail", CubeListBuilder.create().texOffs(92, 83).addBox(-2.0F, -4.0F, -7.0F, 4.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 2.0F, 1.0F));

		PartDefinition tailnearback = tail.addOrReplaceChild("tailnearback", CubeListBuilder.create().texOffs(0, 96).addBox(11.0F, -11.0F, -5.0F, 2.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, 10.0F, 1.0F));

		PartDefinition tailbackpart = tailnearback.addOrReplaceChild("tailbackpart", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tail2_r1 = tailbackpart.addOrReplaceChild("tail2_r1", CubeListBuilder.create().texOffs(91, 105).addBox(1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(14.0F, -6.0F, -1.0F, 0.0F, 0.0F, -2.9671F));

		PartDefinition tail2 = tailnearback.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tail_r1 = tail2.addOrReplaceChild("tail_r1", CubeListBuilder.create().texOffs(48, 75).addBox(0.0F, 0.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, -6.0F, 0.0F, 0.0F, 0.0F, -2.9671F));

		PartDefinition EARs = body.addOrReplaceChild("EARs", CubeListBuilder.create(), PartPose.offset(-5.0F, 3.0F, 3.0F));

		PartDefinition Rightear = EARs.addOrReplaceChild("Rightear", CubeListBuilder.create(), PartPose.offset(3.0F, -18.0F, -5.0F));

		PartDefinition Leftear = EARs.addOrReplaceChild("Leftear", CubeListBuilder.create(), PartPose.offset(3.0F, -18.0F, 0.0F));

		PartDefinition ear_r1 = Leftear.addOrReplaceChild("ear_r1", CubeListBuilder.create().texOffs(77, 100).addBox(-2.0F, -17.0F, -2.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 15.0F, -1.0F, -0.103F, 0.0F, 0.0873F));

		PartDefinition Paws = body.addOrReplaceChild("Paws", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Front_Left_Paw = Paws.addOrReplaceChild("Front_Left_Paw", CubeListBuilder.create(), PartPose.offset(-6.0F, 0.0F, 4.0F));

		PartDefinition caws_1 = Front_Left_Paw.addOrReplaceChild("caws_1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition MIddleleftclaw = caws_1.addOrReplaceChild("MIddleleftclaw", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -22.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 21.0F, 0.0F));

		PartDefinition RightClaw_leftpaw = caws_1.addOrReplaceChild("RightClaw_leftpaw", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 0.0F, -2.0F));

		PartDefinition Left_Claw_Left_paw = caws_1.addOrReplaceChild("Left_Claw_Left_paw", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 0.0F, 2.0F));

		PartDefinition rontleftpaw = Front_Left_Paw.addOrReplaceChild("rontleftpaw", CubeListBuilder.create().texOffs(23, 95).addBox(-7.0F, -1.0F, -3.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -1.0F, 1.0F));

		PartDefinition paw2 = Paws.addOrReplaceChild("paw2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition PawRIghtFootFRont = paw2.addOrReplaceChild("PawRIghtFootFRont", CubeListBuilder.create().texOffs(23, 101).addBox(-4.0F, -1.0F, 4.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -1.0F, -11.0F));

		PartDefinition Caws_Front_Right = paw2.addOrReplaceChild("Caws_Front_Right", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Left_claw_Front = Caws_Front_Right.addOrReplaceChild("Left_claw_Front", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -1.0F, -2.0F));

		PartDefinition Right_claw_Front = Caws_Front_Right.addOrReplaceChild("Right_claw_Front", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 0.0F, -7.0F));

		PartDefinition Middle_claw_Front = Caws_Front_Right.addOrReplaceChild("Middle_claw_Front", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 0.0F, -5.0F));

		PartDefinition paw3 = Paws.addOrReplaceChild("paw3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition caws_3 = paw3.addOrReplaceChild("caws_3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Right_claw_Back_Left = caws_3.addOrReplaceChild("Right_claw_Back_Left", CubeListBuilder.create().texOffs(2, 1).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -1.0F, 2.0F));

		PartDefinition Middle_Claw_Back_Left = caws_3.addOrReplaceChild("Middle_Claw_Back_Left", CubeListBuilder.create().texOffs(2, 1).addBox(0.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, 4.0F));

		PartDefinition Left_Claw_Back_left = caws_3.addOrReplaceChild("Left_Claw_Back_left", CubeListBuilder.create().texOffs(2, 1).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -1.0F, 7.0F));

		PartDefinition Paw_Back_Left_Foot = paw3.addOrReplaceChild("Paw_Back_Left_Foot", CubeListBuilder.create().texOffs(59, 100).addBox(-1.0F, -1.0F, 4.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -1.0F, -2.0F));

		PartDefinition paw4 = Paws.addOrReplaceChild("paw4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Paw_Back_RIght = paw4.addOrReplaceChild("Paw_Back_RIght", CubeListBuilder.create().texOffs(41, 100).addBox(0.0F, -1.0F, 0.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -1.0F, -7.0F));

		PartDefinition Caws_Right_Paw = paw4.addOrReplaceChild("Caws_Right_Paw", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Right_claw_Back_Right2 = Caws_Right_Paw.addOrReplaceChild("Right_claw_Back_Right2", CubeListBuilder.create().texOffs(2, 1).addBox(-0.999F, -1.0F, 0.0436F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 0.0F, -7.0F));

		PartDefinition Left_Claw_Back_right = Caws_Right_Paw.addOrReplaceChild("Left_Claw_Back_right", CubeListBuilder.create().texOffs(2, 1).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -1.0F, -2.0F));

		PartDefinition Middle_Claw_Back_right = Caws_Right_Paw.addOrReplaceChild("Middle_Claw_Back_right", CubeListBuilder.create().texOffs(2, 1).addBox(0.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, -5.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(1, 1).addBox(-9.0F, -22.0F, -4.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Cat.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public ModelPart root() {
        return Cat;
    }
}