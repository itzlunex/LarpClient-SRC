package lol.lunexsolutions;

import net.minecraft.class_238;
import net.minecraft.class_243;

public record PetMeshLoader(class_243 point, class_243 normal, class_243 ring, class_243 ringNormal, double groundY) {
   public PetMeshLoader(class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4) {
      this(arg1, arg2, arg3, arg4, 0.0 / 0.0);
   }

   public static PetMeshLoader sample(class_238 arg0, class_243 arg1, class_243 arg2, BlockRaycastHelper.Type_a arg3) {
      class_243 class_243 = arg0.method_1005();
      class_243 class_243x = arg2.method_1027() < 1.0E-8 ? class_243.method_1020(arg1).method_1029() : arg2.method_1029();
      class_243 class_243xx = arg0.method_992(arg1, arg1.method_1019(class_243x.method_1021(64.0)))
         .orElseGet(
            () -> new class_243(
               Math.clamp(arg1.field_1352, arg0.field_1323, arg0.field_1320),
               Math.clamp(arg1.field_1351, arg0.field_1322, arg0.field_1325),
               Math.clamp(arg1.field_1350, arg0.field_1321, arg0.field_1324)
            )
         );
      class_243 class_243xxx = class_243xx.method_1020(class_243).method_1029();
      if (class_243xxx.method_1027() < 1.0E-8) {
         class_243xxx = new class_243(0.0, 1.0, 0.0);
      }

      class_243 class_243xxxx = new class_243(class_243.field_1352, arg0.field_1322, class_243.field_1350);
      BlockRaycastHelper.Type_l BlockRaycastHelper$type_l = arg3.HAsLq_Type_l(class_243xxxx.method_1031(0.0, 0.25, 0.0), class_243xxxx.method_1031(0.0, -4.0, 0.0));
      return BlockRaycastHelper$type_l != null && BlockRaycastHelper$type_l.normal().field_1351 > 0.5
         ? new PetMeshLoader(
            class_243xx.method_1019(class_243xxx.method_1021(0.025)),
            class_243xxx,
            BlockRaycastHelper$type_l.point().method_1019(BlockRaycastHelper$type_l.normal().method_1021(0.035)),
            BlockRaycastHelper$type_l.normal(),
            BlockRaycastHelper$type_l.point().field_1351
         )
         : new PetMeshLoader(class_243xx.method_1019(class_243xxx.method_1021(0.025)), class_243xxx, class_243xx.method_1019(class_243xxx.method_1021(0.04)), class_243xxx);
   }
}
