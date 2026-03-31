package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.eu2;
import java.util.List;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.SelectedRecord;
import net.metaquotes.metatrader4.types.TradeSymbol;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class TerminalSelected extends TerminalSymbols {
    protected TerminalSelected(Context context) {
        super(context);
    }

    private native void closeBase();

    private native boolean loadBase(String str);

    public String I(String str, long j) {
        StringBuilder p = eu2.p(str, j);
        if (p == null) {
            return null;
        }
        p.append("selected.dat");
        return p.toString();
    }

    public void J() {
        selectedSave();
    }

    public final boolean K(String str) {
        MQString mQString = new MQString();
        mQString.a(str);
        boolean selectedAdd = selectedAdd(mQString);
        mQString.e();
        return selectedAdd;
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean s(String str, long j) {
        String I;
        return super.s(str, j) && (I = I(str, j)) != null && loadBase(I);
    }

    public final native boolean selectedAdd(int i);

    public final native boolean selectedAdd(MQString mQString);

    public final native boolean selectedCanDelete(int i);

    public final native boolean selectedDelete(int[] iArr);

    public final native SelectedRecord selectedGet(MQString mQString);

    public final native boolean selectedGet(List<SelectedRecord> list);

    public final native SelectedRecord selectedGetAt(int i);

    public final native TradeSymbol selectedGetTradable(int i);

    public final native boolean selectedGetTradable(List<TradeSymbol> list);

    public final native boolean selectedHasTradable();

    public final native boolean selectedIsTradable(int i);

    public final native boolean selectedIsTradable(MQString mQString);

    public final native void selectedSave();

    public final native boolean selectedShift(int i, int i2);

    public final native boolean selectedUpdate(int i, SelectedRecord selectedRecord);

    @Override // net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalNetwork
    protected void t(boolean z) {
        super.t(z);
        selectedSave();
        if (z) {
            closeBase();
        }
    }
}
