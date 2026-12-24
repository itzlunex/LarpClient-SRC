package com.larpclient;

public record ModelMatrixHelper(int left, int top, int width, int height, int contentX, int right, int bodyTop, int bottom, int inspectorX, boolean columns, int inspectorWidth) {
   public ModelMatrixHelper(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, boolean arg10) {
      this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, 0);
   }

   public boolean detachedInspector() {
      return this.inspectorWidth > 0;
   }

   public int navigationRight() {
      return this.contentX - 14;
   }

   public boolean containsNavigation(double arg1, double arg3) {
      return arg1 >= this.left && arg1 < this.contentX - 8 && arg3 >= this.top + 12 && arg3 < this.bottom;
   }

   public int moduleCardRight(double arg1) {
      return this.moduleListRight(arg1) - 10;
   }

   public int moduleScrollbarX(double arg1) {
      return this.moduleListRight(arg1) - 3;
   }

   public int presetLeft() {
      return this.left + 8;
   }

   public int presetWidth() {
      return Math.min(108, (this.right - this.presetLeft() - 8) / 2);
   }

   public int lunexPresetLeft() {
      return this.presetLeft() + this.presetWidth() + 8;
   }

   public int navigationTop() {
      return this.top + 56;
   }

   public int navigationGap() {
      return 22;
   }

   public int accountY() {
      return this.bottom - 36;
   }

   public int navigationBottom() {
      return this.accountY() - 8;
   }

   public int navigationPitch(int arg1) {
      return 20;
   }

   public int navigationScrollLimit(int arg1) {
      return Math.max(0, this.navigationPitch(arg1) * arg1 + this.navigationGap() - (this.navigationBottom() - this.navigationTop()));
   }

   public int themeSwitchY() {
      return this.bottom + 6;
   }

   public int themeSwitchHeight() {
      return 20;
   }

   public int profileLeft() {
      return this.lunexPresetLeft() + this.presetWidth() + 12;
   }

   public int profileWidth() {
      return Math.max(1, this.right - this.profileLeft() - 4);
   }

   public int profileY() {
      return this.bottom + 12;
   }

   public int helpLeft() {
      return this.left + 12;
   }

   public int helpWidth() {
      return Math.max(1, this.width - 24);
   }

   public int helpY() {
      return this.bottom + 31;
   }

   public int sunkenX() {
      return this.contentX - 6;
   }

   public int sunkenY() {
      return this.top + 6;
   }

   public int sunkenWidth() {
      return this.right + 4 - this.sunkenX();
   }

   public int sunkenHeight() {
      return this.bottom + 2 - this.sunkenY();
   }

   public int moduleListLeft(double arg1) {
      return this.contentX - (int)Math.round(12.0 * (1.0 - Math.clamp(arg1, 0.0, 1.0)));
   }

   public int moduleListRight(double arg1) {
      if (this.columns && !this.detachedInspector()) {
         int i = Math.min(72, (this.right - this.contentX) / 8);
         return this.inspectorX - 10 + (int)Math.round(i * (1.0 - Math.clamp(arg1, 0.0, 1.0)));
      } else {
         return this.right;
      }
   }

   public ModelMatrixHelper moduleInspector(double arg1) {
      if (this.detachedInspector()) {
         return new ModelMatrixHelper(
            this.inspectorX,
            this.top,
            this.inspectorWidth,
            this.height,
            this.inspectorX,
            this.inspectorX + this.inspectorWidth,
            this.top + 12,
            this.top + this.height - 10,
            this.inspectorX,
            true
         );
      } else if (!this.columns) {
         return new ModelMatrixHelper(this.left, this.top, this.width, this.height, this.contentX, this.right, this.bodyTop, this.bottom, this.contentX, false);
      } else {
         int i = (int)Math.round(12.0 * (1.0 - Math.clamp(arg1, 0.0, 1.0)));
         return new ModelMatrixHelper(
            this.left,
            this.top,
            this.width,
            this.height,
            this.columns ? this.contentX : this.contentX + i,
            this.right + i,
            this.bodyTop,
            this.bottom,
            this.inspectorX + i,
            this.columns
         );
      }
   }

   public int moduleInspectorClipLeft(double arg1) {
      if (this.detachedInspector()) {
         return this.inspectorX;
      } else {
         return this.columns ? Math.max(this.moduleListRight(arg1) + 10, this.moduleInspector(arg1).inspectorX()) : this.contentX;
      }
   }

   public int moduleGridColumns() {
      return this.moduleCardRight(0.0) - this.contentX >= 340 ? 2 : 1;
   }

   public int moduleCardWidth() {
      return Math.max(1, (this.moduleCardRight(0.0) - this.contentX - (this.moduleGridColumns() - 1) * 6) / this.moduleGridColumns());
   }

   public int moduleCardX(int arg1, double arg2) {
      return this.moduleListLeft(arg2) + arg1 % this.moduleGridColumns() * (this.moduleCardWidth() + 6);
   }

   public int moduleContentHeight(int arg1) {
      return (arg1 + this.moduleGridColumns() - 1) / this.moduleGridColumns() * 38;
   }

   public boolean containsWorkspace(double arg1, double arg3) {
      return arg1 >= this.contentX && arg1 < this.right && arg3 >= this.top + 12 && arg3 < this.bottom;
   }

   public ModelMatrixHelper offset(int arg1, int arg2) {
      return new ModelMatrixHelper(
         this.left + arg1,
         this.top + arg2,
         this.width,
         this.height,
         this.contentX + arg1,
         this.right + arg1,
         this.bodyTop + arg2,
         this.bottom + arg2,
         this.inspectorX + arg1,
         this.columns,
         this.inspectorWidth
      );
   }

   public static ModelMatrixHelper calculateModules(int arg0, int arg1, double arg2) {
      int i = Math.max(1, Math.max(Math.min(530, arg0 - 16), Math.min(620, arg0 - 268)));
      int j = Math.max(1, Math.min(408, arg1 - 16));
      int k = arg0 >= 766 ? Math.min(224, arg0 - i - 28) : 0;
      int l = (arg0 - i - k - 12) / 2;
      int i1 = k == 0 ? (arg0 - i) / 2 : l + (int)Math.round(8.0 * (1.0 - Math.clamp(arg2 * 2.0, 0.0, 1.0)));
      int j1 = (arg1 - j) / 2;
      int k1 = Math.min(118, Math.max(106, i / 5));
      int l1 = i1 + k1 + 10;
      int i2 = i1 + i - 10;
      int j2 = k == 0 ? l1 : l + i + 12;
      return new ModelMatrixHelper(i1, j1, i, j, l1, i2, j1 + 50, j1 + j - 44, j2, k > 0, k);
   }

   public static ModelMatrixHelper calculate(int arg0, int arg1) {
      ModelMatrixHelper xm = calculateModules(arg0, arg1, 0.0);
      return new ModelMatrixHelper(xm.left(), xm.top(), xm.width(), xm.height(), xm.contentX(), xm.right(), xm.bodyTop(), xm.bottom(), xm.contentX(), false);
   }
}
