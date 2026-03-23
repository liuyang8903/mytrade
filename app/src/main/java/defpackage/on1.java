package defpackage;

import java.util.ArrayList;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.TradeSymbol;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class on1 {
    public static String a(a aVar) {
        String str = null;
        String i = Settings.i("Trade.SymbolName", null);
        ArrayList arrayList = new ArrayList();
        if (aVar != null) {
            aVar.selectedGetTradable(arrayList);
        }
        if (i != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                TradeSymbol tradeSymbol = (TradeSymbol) obj;
                if (i.equals(tradeSymbol.b)) {
                    str = tradeSymbol.b;
                    break;
                }
            }
        }
        return (str != null || arrayList.size() <= 0) ? str : ((TradeSymbol) arrayList.get(0)).b;
    }
}
