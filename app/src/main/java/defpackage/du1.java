package defpackage;

import java.util.ArrayList;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.TradeSymbol;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class du1 {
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
