package defpackage;

import android.content.Context;
import android.content.res.Resources;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v33 extends TradeTableRowView {
    private static int E = 0;
    private static int F = 0;
    private static int G = 0;
    private static int H = 0;
    private static int I = 0;
    private static int J = -16777216;
    private static int K = -16777216;
    public boolean D;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends b {
        a() {
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int b() {
            Object tag = v33.this.getTag();
            if (!(tag instanceof TradeRecord)) {
                return super.b();
            }
            TradeRecord tradeRecord = (TradeRecord) tag;
            byte b = tradeRecord.b;
            double d = (b == 5 || b == 3) ? 100.0d : 10.0d;
            double a = o33.a(tradeRecord);
            double b2 = o33.b(tradeRecord);
            if (a <= 0.0d && b2 <= 0.0d) {
                return 0;
            }
            if (a <= d && b2 <= d) {
                return a < b2 ? v33.G : v33.H;
            }
            if (a <= d) {
                return v33.G;
            }
            if (b2 <= d) {
                return v33.H;
            }
            return 0;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public String d(int i) {
            return (((TradeTableRowView) v33.this).A == null || i < 0 || i >= ((TradeTableRowView) v33.this).A.length || ((TradeTableRowView) v33.this).A[i] == null) ? "" : ((TradeTableRowView) v33.this).A[i];
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int e(int i) {
            if (i == 2) {
                Object tag = v33.this.getTag();
                if (tag instanceof TradeRecord) {
                    int i2 = ((TradeRecord) tag).e;
                    return (i2 == 0 || i2 == 2 || i2 == 4) ? v33.E : (i2 == 1 || i2 == 3 || i2 == 5) ? v33.F : v33.I;
                }
            }
            return TradeTableRowView.B.equals(d(i)) ? v33.K : v33.J;
        }

        @Override // v33.b, net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public float g(int i) {
            if (i != 8 || v33.this.D) {
                return b.b[i];
            }
            return 0.0f;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class b extends TradeTableRowView.a {
        protected static final float[] b = {1.0f, 1.5f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.5f, 1.0f, 1.0f, 1.0f};
        protected final int[] a = {R.string.order, R.string.time_trade, R.string.type, R.string.volume_trade, R.string.symbol, R.string.price_trade, R.string.sl_trade, R.string.tp_trade, R.string.time_trade, R.string.price_trade, R.string.swap_trade, R.string.profit_trade};

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int a() {
            return b.length;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public void c(int i, int[] iArr) {
            if (i == 0) {
                iArr[0] = 16;
                iArr[1] = 8;
            } else if (i == 1) {
                iArr[0] = 8;
                iArr[1] = 0;
            } else {
                iArr[0] = 0;
                iArr[1] = 16;
            }
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int f(int i) {
            return i == 0 ? 3 : 5;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public float g(int i) {
            return b[i];
        }
    }

    public v33(Context context) {
        super(context);
        this.D = false;
        setupUI(context);
    }

    public static boolean s(int i) {
        return i == b.b.length - 1;
    }

    public static boolean t(int i) {
        return i == 6;
    }

    public static boolean u(int i) {
        return i == 7;
    }

    @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), (int) ml1.b(32.0f));
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag(obj);
        w();
    }

    protected void setupUI(Context context) {
        Resources resources = context == null ? null : context.getResources();
        if (resources != null) {
            E = resources.getColor(R.color.trade_blue);
            F = resources.getColor(R.color.trade_red);
            I = resources.getColor(R.color.trade_gray);
            G = resources.getColor(R.color.indicator_red);
            H = resources.getColor(R.color.indicator_green);
            J = resources.getColor(R.color.text_color_default);
            K = resources.getColor(R.color.dash_gray);
        }
        setAdapter(new a());
    }

    public void v() {
        this.D = true;
    }

    public void w() {
        this.A = new String[12];
        Object tag = getTag();
        if (tag instanceof TradeRecord) {
            TradeRecord tradeRecord = (TradeRecord) tag;
            boolean z = tradeRecord.e <= 5;
            this.A[0] = String.valueOf(tradeRecord.c);
            this.A[1] = c03.e(tradeRecord.i);
            this.A[2] = tradeRecord.b();
            this.A[3] = z ? c03.s(tradeRecord.f, true) : "";
            String[] strArr = this.A;
            strArr[4] = z ? tradeRecord.a : "";
            strArr[5] = z ? e(tradeRecord.m, tradeRecord.b) : "";
            this.A[6] = z ? e(tradeRecord.g, tradeRecord.b) : "";
            this.A[7] = z ? e(tradeRecord.h, tradeRecord.b) : "";
            this.A[8] = (z && this.D) ? c03.e(tradeRecord.j) : "";
            this.A[9] = z ? e(tradeRecord.n, tradeRecord.b) : "";
            this.A[10] = z ? tradeRecord.d() ? TradeTableRowView.B : c03.h(tradeRecord.p) : tradeRecord.d;
            this.A[11] = tradeRecord.d() ? TradeTableRowView.B : c03.h(tradeRecord.l);
        }
        invalidate();
    }
}
