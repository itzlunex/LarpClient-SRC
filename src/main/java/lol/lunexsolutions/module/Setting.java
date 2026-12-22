package lol.lunexsolutions.module;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public abstract class Setting<T> {
   private final String name;
   private final String description;
   private T value;
   private final T defaultValue;
   private Consumer<T> changeListener;
   private BooleanSupplier visibilityPredicate = () -> true;
   private String displayNameOverride;

   public Setting<T> visibleWhen(BooleanSupplier arg1) {
      this.visibilityPredicate = arg1;
      return this;
   }

   public boolean isVisible() {
      return this.visibilityPredicate.getAsBoolean();
   }

   public Setting(String arg1, String arg2, T arg3) {
      this.name = arg1;
      this.description = arg2;
      this.value = arg3;
      this.defaultValue = arg3;
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return this.displayNameOverride != null ? this.displayNameOverride : this.name;
   }

   public Setting<T> displayName(String arg1) {
      this.displayNameOverride = arg1;
      return this;
   }

   public String getDescription() {
      return this.description;
   }

   public T getValue() {
      return this.value;
   }

   public void setValue(T arg1) {
      this.value = arg1;
      if (this.changeListener != null) {
         this.changeListener.accept(arg1);
      }
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }

   public void reset() {
      this.setValue(this.defaultValue);
   }

   public Setting<T> onChanged(Consumer<T> arg1) {
      this.changeListener = arg1;
      return this;
   }

   public abstract String getValueAsString();
}
