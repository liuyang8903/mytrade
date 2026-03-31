package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.eu2;
import java.io.File;
import java.util.List;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.SymbolInfo;
import net.metaquotes.metatrader4.types.SymbolRecord;
import net.metaquotes.metatrader4.types.SymbolsGroupRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class TerminalSymbols extends TerminalAccounts {
    protected TerminalSymbols(Context context) {
        super(context);
    }

    private native boolean loadBase(String str);

    private native void shutdownBases();

    @Override // net.metaquotes.metatrader4.terminal.TerminalAccounts
    public boolean D(String str, long j) {
        if (!super.D(str, j)) {
            return false;
        }
        StringBuilder p = eu2.p(str, j);
        if (p == null) {
            return true;
        }
        eu2.b(new File(p.toString()));
        return true;
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean s(String str, long j) {
        StringBuilder p = eu2.p(str, j);
        return p != null && loadBase(p.toString());
    }

    public final native boolean symbolsGet(int i, List<SymbolRecord> list, boolean z);

    public final native boolean symbolsGet(MQString mQString, List<SymbolRecord> list, boolean z);

    public final native boolean symbolsGetGroups(List<SymbolsGroupRecord> list);

    public final native SymbolInfo symbolsInfo(int i);

    public final native SymbolInfo symbolsInfo(MQString mQString);

    @Override // net.metaquotes.metatrader4.terminal.TerminalNetwork
    protected void t(boolean z) {
        if (z) {
            shutdownBases();
        }
    }
}
