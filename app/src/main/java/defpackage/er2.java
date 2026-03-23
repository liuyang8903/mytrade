package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class er2 extends PopupWindow implements View.OnTouchListener, sy1, PopupWindow.OnDismissListener, View.OnClickListener {
    private static int B = 0;
    private static int C = 0;
    private static int D = -16711936;
    private static int E = -65536;
    protected static final String F = new String(Character.toChars(8212));
    private static final int G = (int) of1.b(8.0f);
    private b A;
    private TradeRecord m;
    private boolean n;
    private TextView o;
    private TextView p;
    private ImageView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private TextView u;
    private TextView v;
    private TextView w;
    private final Context x;
    private int y;
    private DecimalFormat z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends Drawable {
        private static final float e = of1.a() * 5.0f;
        private static final float f;
        private static final float[] g;
        private static final float h;
        private final int a;
        private final int b;
        private final int c;
        private final Paint d = new Paint();

        static {
            float a = of1.a() * 18.0f;
            f = a;
            h = (float) (6.283185307179586d / a);
            g = new float[(int) a];
            int i = 0;
            while (true) {
                float[] fArr = g;
                if (i >= fArr.length - 1) {
                    return;
                }
                fArr[i] = (float) ((e / 2.0f) * (Math.cos((-3.141592653589793d) + (h * i)) + 1.0d));
                i++;
            }
        }

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            this.d.setColor(this.b);
            this.d.setStrokeWidth(of1.a());
            int i = 0;
            int i2 = 1;
            if (this.a != 80) {
                while (true) {
                    float[] fArr = g;
                    if (i >= fArr.length) {
                        break;
                    }
                    canvas.drawLine(i, bounds.height() - fArr[i], (fArr.length - 1) - i, bounds.height() - fArr[(fArr.length - 1) - i], this.d);
                    i++;
                }
            } else {
                while (true) {
                    float[] fArr2 = g;
                    if (i >= fArr2.length) {
                        break;
                    }
                    canvas.drawLine(i, fArr2[i], (fArr2.length - 1) - i, fArr2[(fArr2.length - 1) - i], this.d);
                    i++;
                }
            }
            this.d.setColor(this.c);
            this.d.setAntiAlias(true);
            if (this.a == 80) {
                while (true) {
                    float[] fArr3 = g;
                    if (i2 >= fArr3.length) {
                        return;
                    }
                    int i3 = i2 - 1;
                    canvas.drawLine(i3, fArr3[i3], i2, fArr3[i2], this.d);
                    i2++;
                }
            } else {
                while (true) {
                    float[] fArr4 = g;
                    if (i2 >= fArr4.length) {
                        return;
                    }
                    int i4 = i2 - 1;
                    canvas.drawLine(i4, bounds.height() - fArr4[i4], i2, bounds.height() - fArr4[i2], this.d);
                    i2++;
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.d.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.d.setColorFilter(colorFilter);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void a(View view, TradeRecord tradeRecord);
    }

    public er2(Context context) {
        super(context);
        this.n = false;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.y = -1;
        this.x = context;
        View inflate = View.inflate(context, R.layout.fragment_trade_details, null);
        if (inflate == null) {
            return;
        }
        DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance();
        decimalFormatSymbols.setDecimalSeparator('.');
        this.z = new DecimalFormat("0.00", decimalFormatSymbols);
        setContentView(inflate);
        setTouchInterceptor(this);
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(R.style.Animations_PopDownMenu_Center);
        setWindowLayoutMode(-2, -2);
        setHeight(1);
        setWidth(1);
        setOnDismissListener(this);
        Resources resources = context.getResources();
        if (resources != null) {
            setBackgroundDrawable(new net.metaquotes.common.ui.a(resources, 0, of1.b(4.0f), of1.b(10.0f), of1.b(10.0f)));
            D = resources.getColor(R.color.value_growth);
            E = resources.getColor(R.color.value_falling);
            B = resources.getColor(R.color.trade_blue);
            C = resources.getColor(R.color.trade_red);
        }
    }

    private TextView b(ViewGroup viewGroup, LayoutInflater layoutInflater, String str, CharSequence charSequence) {
        return c(viewGroup, layoutInflater, str, charSequence, c70.c(this.x, R.color.text_color_default));
    }

    private TextView c(ViewGroup viewGroup, LayoutInflater layoutInflater, String str, CharSequence charSequence, int i) {
        if (viewGroup == null || layoutInflater == null || str == null || charSequence == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.record_trade_info_line, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R.id.title);
        if (textView != null) {
            textView.setText(str);
        }
        int n = n(textView, str);
        TextView textView2 = (TextView) inflate.findViewById(R.id.value);
        if (textView2 != null) {
            textView2.setTextColor(i);
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence);
            }
        }
        int n2 = n + n(textView2, charSequence.toString()) + G;
        if (this.y < n2) {
            this.y = n2;
            viewGroup.setLayoutParams(new LinearLayout.LayoutParams(n2, -2));
        }
        viewGroup.addView(inflate);
        return textView2;
    }

    private void d(int i) {
        View findViewById;
        View contentView = getContentView();
        if (contentView == null || (findViewById = contentView.findViewById(i)) == null) {
            return;
        }
        findViewById.setOnClickListener(this);
    }

    private void e(Resources resources) {
        View contentView;
        if (resources == null || (contentView = getContentView()) == null) {
            return;
        }
        int color = resources.getColor(R.color.dialog_blue_bar);
        int color2 = resources.getColor(android.R.color.white);
        View findViewById = contentView.findViewById(R.id.bottom_mark);
        if (findViewById != null) {
            if (this.n) {
                findViewById.setBackgroundDrawable(new a(80, color2, color2));
            } else {
                findViewById.setBackgroundDrawable(new a(80, color, color));
            }
        }
        View findViewById2 = contentView.findViewById(R.id.top_mark);
        if (findViewById2 != null) {
            findViewById2.setBackgroundDrawable(new a(48, color2, color2));
        }
    }

    private String f(double d, int i) {
        return ir2.d(d, i) == 0.0d ? F : yn2.n(d, i, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l() {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er2.l():void");
    }

    private void m(int i, int i2) {
        View findViewById;
        View contentView = getContentView();
        if (contentView == null || (findViewById = contentView.findViewById(i)) == null) {
            return;
        }
        findViewById.setVisibility(i2);
    }

    private int n(TextView textView, String str) {
        if (textView == null || str == null || this.x == null) {
            return -1;
        }
        TextPaint paint = textView.getPaint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width() + rect.left;
    }

    private void o() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        TradeRecord tradeRecord = this.m;
        if (tradeRecord == null) {
            if (this.n) {
                return;
            }
            dismiss();
            return;
        }
        if (this.n) {
            r0.tradeUpdate(tradeRecord);
        } else {
            this.m = r0.tradeGet(tradeRecord.c);
        }
        TradeRecord tradeRecord2 = this.m;
        if (tradeRecord2 == null) {
            if (this.n) {
                return;
            }
            dismiss();
            return;
        }
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(yn2.h(tradeRecord2.l));
            if (this.m.l < 0.0d) {
                this.o.setTextColor(C);
            } else {
                this.o.setTextColor(B);
            }
        }
        TextView textView2 = this.p;
        if (textView2 != null) {
            TradeRecord tradeRecord3 = this.m;
            textView2.setText(yn2.n(tradeRecord3.n, tradeRecord3.b, 0));
        }
        TradeRecord tradeRecord4 = this.m;
        p(true, ((tradeRecord4.n / tradeRecord4.m) - 1.0d) * 100.0d);
        TextView textView3 = this.s;
        if (textView3 != null) {
            TradeRecord tradeRecord5 = this.m;
            textView3.setText(f(tradeRecord5.g, tradeRecord5.b));
        }
        TextView textView4 = this.t;
        if (textView4 != null) {
            TradeRecord tradeRecord6 = this.m;
            textView4.setText(f(tradeRecord6.h, tradeRecord6.b));
        }
        if (this.v != null && !TextUtils.isEmpty(this.m.a)) {
            TradeRecord tradeRecord7 = this.m;
            if (tradeRecord7.k != 0) {
                this.v.setText(tradeRecord7.a());
            } else {
                this.v.setText(F);
            }
        }
        TextView textView5 = this.w;
        if (textView5 != null) {
            TradeRecord tradeRecord8 = this.m;
            textView5.setText(f(tradeRecord8.m, tradeRecord8.b));
        }
        TextView textView6 = this.u;
        if (textView6 != null) {
            TradeRecord tradeRecord9 = this.m;
            textView6.setText(f(tradeRecord9.p, tradeRecord9.b));
        }
    }

    private void p(boolean z, double d) {
        if (this.r == null || this.q == null) {
            return;
        }
        if (z) {
            String str = this.z.format(d) + "%";
            if (d > 0.0d) {
                this.q.setVisibility(0);
                this.q.setImageResource(R.drawable.ic_growth);
                this.r.setTextColor(D);
                this.r.setText(str);
                return;
            }
            if (d < 0.0d) {
                this.q.setVisibility(0);
                this.q.setImageResource(R.drawable.ic_falling);
                this.r.setTextColor(E);
                this.r.setText(str);
                return;
            }
        }
        this.q.setVisibility(8);
        this.r.setText((CharSequence) null);
    }

    private void q(ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3) {
        View findViewById;
        View contentView = getContentView();
        if (contentView == null || viewGroup == null || viewGroup2 == null || viewGroup3 == null || (findViewById = contentView.findViewById(R.id.content_center)) == null) {
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                i += childAt.getMeasuredWidth() + G;
            }
        }
        int paddingRight = ((i / 2) - findViewById.getPaddingRight()) - findViewById.getPaddingLeft();
        if (paddingRight > this.y) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(paddingRight, -2);
            viewGroup2.setLayoutParams(layoutParams);
            viewGroup3.setLayoutParams(layoutParams);
        }
    }

    @Override // defpackage.sy1
    public void a(int i, int i2, Object obj) {
        o();
    }

    public void g(int i) {
        View contentView = getContentView();
        View findViewById = contentView == null ? null : contentView.findViewById(R.id.bottom_mark);
        View findViewById2 = contentView != null ? contentView.findViewById(R.id.top_mark) : null;
        if (i != 1) {
            if (findViewById2 != null) {
                findViewById2.setVisibility(8);
            }
            if (findViewById != null) {
                findViewById.setVisibility(0);
                return;
            }
            return;
        }
        if (findViewById2 != null) {
            findViewById2.setVisibility(0);
        }
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    public void h(b bVar) {
        this.A = bVar;
    }

    public void i(TradeRecord tradeRecord, boolean z) {
        this.m = tradeRecord;
        this.n = z;
        k();
    }

    public void j(TradeRecord tradeRecord, boolean z) {
        this.m = tradeRecord;
        this.n = z;
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k() {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er2.k():void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar = this.A;
        if (bVar != null) {
            bVar.a(view, this.m);
        }
        dismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.f((short) 1000, this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        InputMethodManager inputMethodManager;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int measuredHeight = iArr[1] + view.getMeasuredHeight();
        if (i2 < 0 && measuredHeight < Math.abs(i2)) {
            i2 = -view.getMeasuredHeight();
            g(1);
        }
        super.showAsDropDown(view, i, i2);
        Context context = view.getContext();
        if (context != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.e((short) 1000, this);
    }
}
