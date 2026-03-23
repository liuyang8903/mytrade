package net.metaquotes.metatrader4.terminal;

import android.app.ActivityManager;
import android.content.Context;
import defpackage.ji2;
import defpackage.sy1;
import defpackage.y10;
import java.util.List;
import net.metaquotes.metatrader4.MT4Application;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.ChartColorInfo;
import net.metaquotes.metatrader4.types.ChartWindowInfo;
import net.metaquotes.metatrader4.types.IndicatorDescription;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class TerminalHistory extends TerminalTrade {
    private static ChartRenderer j;
    private static final Object k = new Object();
    private final int b;
    private int c;
    private String d;
    private int e;
    private boolean f;
    private final sy1 g;
    private boolean h;
    private final sy1 i;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            TerminalHistory.this.c = i;
            if (obj == null || !(obj instanceof MQString)) {
                TerminalHistory.this.d = null;
                TerminalHistory.this.e = 0;
                TerminalHistory.this.f = false;
            } else {
                TerminalHistory.this.d = obj.toString();
                TerminalHistory.this.e = i2;
                TerminalHistory terminalHistory = TerminalHistory.this;
                MQString mQString = (MQString) obj;
                terminalHistory.f = terminalHistory.selectedIsTradable(mQString);
                mQString.e();
            }
            Publisher.publish(32764, TerminalHistory.this.c, TerminalHistory.this.e, TerminalHistory.this.d);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements sy1 {
        b() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            TerminalHistory.this.V();
        }
    }

    protected TerminalHistory(Context context) {
        super(context);
        this.c = 0;
        this.d = null;
        this.e = 0;
        this.f = false;
        this.g = new a();
        this.h = false;
        this.i = new b();
        ((ActivityManager) TerminalNative._sAppContext.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
        this.b = Math.max((int) ((Math.log(r0.availMem / 1048576) - 4.0d) * 1000.0d), 1500) * 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void V() {
        net.metaquotes.metatrader4.terminal.a r0;
        if (this.h) {
            return;
        }
        StringBuilder o = ji2.o();
        if (o == null) {
            return;
        }
        o.append("charts.dat");
        boolean loadChart = loadChart(o.toString(), y10.a(TerminalNative._sAppContext));
        this.h = loadChart;
        if (loadChart && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null) {
            y10.c(r0, TerminalNative._sAppContext);
        }
    }

    private native boolean initialize(int i, String str);

    private native boolean initializeIndicators(String str);

    private native boolean initializeObjects();

    private native boolean loadChart(String str, boolean z);

    private native void shutdown(boolean z);

    public void T() {
        Publisher.subscribe(1007, this.i);
        V();
    }

    public void U() {
        Publisher.unsubscribe(1007, this.i);
        this.h = false;
    }

    public int W() {
        return this.e;
    }

    public int X() {
        return this.c;
    }

    public String Y() {
        return this.d;
    }

    public boolean Z() {
        return this.f;
    }

    public ChartRenderer a0() {
        ChartRenderer chartRenderer;
        if (!MT4Application.g()) {
            return null;
        }
        synchronized (k) {
            try {
                if (j == null) {
                    j = new ChartRenderer(TerminalNative._sAppContext);
                }
                chartRenderer = j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return chartRenderer;
    }

    protected void b0(Context context) {
        synchronized (k) {
            try {
                ChartRenderer chartRenderer = j;
                if (chartRenderer != null) {
                    chartRenderer.g(context);
                    j.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final native boolean historyChartAskLine();

    public final native boolean historyChartAskLine(boolean z);

    public final native int historyChartBorderRight();

    public final native boolean historyChartClick(float f, float f2);

    public final native void historyChartColorScheme(int i, boolean z);

    public final native void historyChartColorScheme(ChartColorInfo chartColorInfo, boolean z);

    public final native int historyChartCursorMode();

    public final native void historyChartCursorMode(int i);

    public final native boolean historyChartDataWindow();

    public final native boolean historyChartDataWindow(boolean z);

    public final native ChartColorInfo historyChartGetCurrentColors();

    public final native ChartColorInfo historyChartGetDefaultColors(int i, boolean z);

    public final native int historyChartMode();

    public final native boolean historyChartMode(int i);

    public final native boolean historyChartMove(float f, float f2, float f3, float f4, float f5, float f6);

    public final native boolean historyChartOHLC();

    public final native boolean historyChartOHLC(boolean z);

    public final native boolean historyChartObjShared();

    public final native boolean historyChartObjShared(boolean z);

    public final native boolean historyChartPeriod(int i);

    public final native boolean historyChartPointerDown(float f, float f2);

    public final native boolean historyChartPointerUp(float f, float f2);

    public final native boolean historyChartRuler(int i, float f, float f2);

    protected final native boolean historyChartSave();

    public final native int historyChartScale();

    public final native void historyChartScale(float f, float f2);

    public final native void historyChartScaleSet(float f);

    public final native boolean historyChartSeparator();

    public final native boolean historyChartSeparator(boolean z);

    public final native void historyChartStopMove();

    public final native boolean historyChartSymbol(int i);

    public final native boolean historyChartSymbol(MQString mQString);

    public final native int historyChartTextColor();

    public final native boolean historyChartTrade();

    public final native boolean historyChartTrade(boolean z);

    public final native boolean historyChartVolumes();

    public final native boolean historyChartVolumes(boolean z);

    public final native boolean historyChartWindows(List<ChartWindowInfo> list);

    public final native int historyIndicatorAdd(boolean z);

    public final native int historyIndicatorCreate(int i, String str);

    public final native void historyIndicatorDelete();

    public final native boolean historyIndicatorDelete(int i, int i2);

    public final native boolean historyIndicatorInfo(int i, int i2, IndicatorInfo indicatorInfo);

    public final native boolean historyIndicatorInfo(IndicatorInfo indicatorInfo);

    public final native boolean historyIndicatorLevelsDefault();

    public final native boolean historyIndicatorLevelsDefault(int i, int i2);

    public final native boolean historyIndicatorSettingsDefault();

    public final native boolean historyIndicatorSettingsDefault(int i, int i2);

    public final native boolean historyIndicatorUpdate(int i, int i2, IndicatorInfo indicatorInfo);

    public final native boolean historyIndicatorUpdate(IndicatorInfo indicatorInfo);

    public final native boolean historyIndicatorsGet(List<IndicatorDescription> list);

    public final native void historySync();

    @Override // net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean k(long j2) {
        U();
        return super.k(j2);
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean l(long j2, String str, boolean z) {
        U();
        return super.l(j2, str, z);
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalTrade, net.metaquotes.metatrader4.terminal.TerminalSelected, net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean s(String str, long j2) {
        StringBuilder i;
        if (!super.s(str, j2) || (i = ji2.i(str)) == null || !initialize(this.b, i.toString())) {
            return false;
        }
        StringBuilder o = ji2.o();
        if (o != null) {
            o.append("indicator.dat");
            if (!initializeIndicators(o.toString())) {
                return false;
            }
        }
        if (!TerminalPublisher.a((short) 3001, this.g)) {
            e((short) 3001, this.g);
        }
        T();
        if (!initializeObjects()) {
            return false;
        }
        synchronized (k) {
            try {
                ChartRenderer chartRenderer = j;
                if (chartRenderer != null) {
                    chartRenderer.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalTrade, net.metaquotes.metatrader4.terminal.TerminalSelected, net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalNetwork
    protected void t(boolean z) {
        super.t(z);
        shutdown(z);
        if (z) {
            f((short) 3001, this.g);
            this.c = 0;
            this.e = 0;
            this.d = null;
            this.f = false;
            d(32764, 0, 0, null);
        }
    }
}
