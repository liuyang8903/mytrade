package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.ji2;
import java.io.File;
import java.util.List;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.SymbolInfo;
import net.metaquotes.metatrader4.types.SymbolRecord;
import net.metaquotes.metatrader4.types.SymbolsGroupRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        StringBuilder q = ji2.q(str, j);
        if (q == null) {
            return true;
        }
        ji2.b(new File(q.toString()));
        return true;
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean s(String str, long j) {
        StringBuilder q = ji2.q(str, j);
        return q != null && loadBase(q.toString());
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
