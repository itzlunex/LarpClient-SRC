package lol.lunexsolutions.module;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1799;
import net.minecraft.class_332;

public class ModeSetting extends Setting<String> {
   private List<String> R;

   public ModeSetting(String arg1, String arg2, String arg3, String... arg4) {
      super(arg1, arg2, arg3);
      this.R = List.of(arg4);
   }

   public boolean acceptsValue(String arg1) {
      return this.R.contains(arg1);
   }

   public void setValue(String arg1) {
      if (!this.R.contains(arg1)) {
         throw new IllegalArgumentException("Unknown mode: " + arg1);
      } else {
         super.setValue(arg1);
      }
   }

   public void oAsVoid(List<String> arg1) {
      ArrayList arraylist = new ArrayList<>(arg1);
      if (!arraylist.contains(this.getValue())) {
         arraylist.add(this.getValue());
      }

      this.R = List.copyOf(arraylist);
   }

   public List<String> getModes() {
      return this.R;
   }

   public List<String> getVisibleModes() {
      return this.getModes();
   }

   public class_1799 getModeIcon(String arg1) {
      return class_1799.field_8037;
   }

   public int drawModeIcon(class_332 arg1, String arg2, int arg3, int arg4) {
      return 0;
   }

   public boolean isSearchable() {
      return false;
   }

   public String getModeLabel(String arg1) {
      return arg1;
   }

   public List<String> EAsList(String arg1) {
      String s = arg1.strip().toLowerCase(Locale.ROOT).replace('_', ' ');
      if (s.isEmpty()) {
         return this.getVisibleModes();
      } else {
         String[] astring = s.split("\\s+");
         return this.getVisibleModes().stream().filter(var2x -> {
            String s1 = (this.getModeLabel(var2x) + " " + var2x).toLowerCase(Locale.ROOT).replace('_', ' ');
            return Arrays.stream(astring).allMatch(s1::contains);
         }).sorted(Comparator.comparingInt(var2xx -> this.getModeLabel(var2xx).toLowerCase(Locale.ROOT).replace((char)95, (char)32).equals(s) ? 0 : 1)).toList();
      }
   }

   public void pAsVoid() {
      List list = this.getVisibleModes();
      int i = list.indexOf(this.getValue());
      int j = (i + 1) % list.size();
      this.setValue((String)list.get(j));
   }

   public void Obf_5819aee9() {
      List list = this.getVisibleModes();
      int i = list.indexOf(this.getValue());
      int j = (i - 1 + list.size()) % list.size();
      this.setValue((String)list.get(j));
   }

   public boolean pAsBoolean(String arg1) {
      return this.getValue().equalsIgnoreCase(arg1);
   }

   @Override
   public String getValueAsString() {
      return this.getValue();
   }
}
