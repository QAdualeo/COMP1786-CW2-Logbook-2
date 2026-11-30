import com.comp1786.cw2.logbook2.*;
public class EventRulesTest {
 private static int count;
 static void check(boolean value) {count++;if(!value)throw new AssertionError("Check "+count);}
 public static void main(String[] args) {
  for(String date:new String[]{"01/12/2026","29/02/2028","31/12/2100","01/01/1900"})check(EventRules.dateError(date)==null);
  for(String date:new String[]{"","31/02/2026","29/02/2027","31/04/2026","1/12/2026","2026-12-01","00/12/2026","01/13/2026","01/01/1899","01/01/2101"})check(EventRules.dateError(date)!=null);
  check(EventRules.required("  ","Name")!=null);check(EventRules.required("a".repeat(121),"Name")!=null);
  check(EventRules.required(" Workshop ","Name")==null);
  for(String type:EventRules.TYPES)check(EventRules.typeError(type)==null);
  check(EventRules.typeError("Select event type")!=null);check(EventRules.typeError("Invalid")!=null);
  Event e=new Event(" Workshop ","15/12/2026"," Room 201 "," Society ","Workshop");
  check(e.name.equals("Workshop"));check(e.location.equals("Room 201"));
  MemoryStore.add(e);check(MemoryStore.all().size()==1);
  try{MemoryStore.all().clear();throw new AssertionError();}catch(UnsupportedOperationException good){count++;}
  try{MemoryStore.add(new Event("","15/12/2026","A","B","Other"));throw new AssertionError();}catch(IllegalArgumentException good){count++;}
  check(MemoryStore.all().size()==1);
  System.out.println("PASS: "+count+" date, required-field, type, trimming and memory-store checks.");
 }
}
