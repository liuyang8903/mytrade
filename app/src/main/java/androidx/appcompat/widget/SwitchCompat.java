package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.emoji2.text.e;
import defpackage.a7;
import defpackage.d02;
import defpackage.i4;
import defpackage.ix2;
import defpackage.lf0;
import defpackage.so2;
import defpackage.v22;
import defpackage.y12;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    private static final Property h0 = new a(Float.class, "thumbPos");
    private static final int[] i0 = {R.attr.state_checked};
    private CharSequence A;
    private CharSequence B;
    private CharSequence C;
    private CharSequence D;
    private boolean E;
    private int F;
    private int G;
    private float H;
    private float I;
    private VelocityTracker J;
    private int K;
    float L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private boolean T;
    private final TextPaint U;
    private ColorStateList V;
    private Layout W;
    private Layout a0;
    private TransformationMethod b0;
    ObjectAnimator c0;
    private final p d0;
    private i e0;
    private b f0;
    private final Rect g0;
    private Drawable m;
    private ColorStateList n;
    private PorterDuff.Mode o;
    private boolean p;
    private boolean q;
    private Drawable r;
    private ColorStateList s;
    private PorterDuff.Mode t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private int y;
    private boolean z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.L);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b extends e.f {
        private final Reference a;

        b(SwitchCompat switchCompat) {
            this.a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.e.f
        public void a(Throwable th) {
            SwitchCompat switchCompat = (SwitchCompat) this.a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            SwitchCompat switchCompat = (SwitchCompat) this.a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d02.K);
    }

    private void a(boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) h0, z ? 1.0f : 0.0f);
        this.c0 = ofFloat;
        ofFloat.setDuration(250L);
        this.c0.setAutoCancel(true);
        this.c0.start();
    }

    private void b() {
        Drawable drawable = this.m;
        if (drawable != null) {
            if (this.p || this.q) {
                Drawable mutate = lf0.r(drawable).mutate();
                this.m = mutate;
                if (this.p) {
                    lf0.o(mutate, this.n);
                }
                if (this.q) {
                    lf0.p(this.m, this.o);
                }
                if (this.m.isStateful()) {
                    this.m.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.r;
        if (drawable != null) {
            if (this.u || this.v) {
                Drawable mutate = lf0.r(drawable).mutate();
                this.r = mutate;
                if (this.u) {
                    lf0.o(mutate, this.s);
                }
                if (this.v) {
                    lf0.p(this.r, this.t);
                }
                if (this.r.isStateful()) {
                    this.r.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.c0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    private static float f(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod f = getEmojiTextViewHelper().f(this.b0);
        return f != null ? f.getTransformation(charSequence, this) : charSequence;
    }

    private i getEmojiTextViewHelper() {
        if (this.e0 == null) {
            this.e0 = new i(this);
        }
        return this.e0;
    }

    private boolean getTargetCheckedState() {
        return this.L > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((h0.b(this) ? 1.0f - this.L : this.L) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.r;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.g0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.m;
        Rect d = drawable2 != null ? r.d(drawable2) : r.c;
        return ((((this.M - this.O) - rect.left) - rect.right) - d.left) - d.right;
    }

    private boolean h(float f, float f2) {
        if (this.m == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.m.getPadding(this.g0);
        int i = this.Q;
        int i2 = this.G;
        int i3 = i - i2;
        int i4 = (this.P + thumbOffset) - i2;
        int i5 = this.O + i4;
        Rect rect = this.g0;
        return f > ((float) i4) && f < ((float) (((i5 + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.S + i2));
    }

    private Layout i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.U, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.C;
            if (charSequence == null) {
                charSequence = getResources().getString(y12.c);
            }
            ix2.J0(this, charSequence);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.A;
            if (charSequence == null) {
                charSequence = getResources().getString(y12.d);
            }
            ix2.J0(this, charSequence);
        }
    }

    private void o(int i, int i2) {
        n(i != 1 ? i != 2 ? i != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i2);
    }

    private void p() {
        if (this.f0 == null && this.e0.b() && androidx.emoji2.text.e.i()) {
            androidx.emoji2.text.e c = androidx.emoji2.text.e.c();
            int e = c.e();
            if (e == 3 || e == 0) {
                b bVar = new b(this);
                this.f0 = bVar;
                c.t(bVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.F = 0;
        boolean z = true;
        boolean z2 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z2) {
            this.J.computeCurrentVelocity(1000);
            float xVelocity = this.J.getXVelocity();
            if (Math.abs(xVelocity) <= this.K) {
                z = getTargetCheckedState();
            } else if (!h0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z = false;
            }
        } else {
            z = isChecked;
        }
        if (z != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.C = charSequence;
        this.D = g(charSequence);
        this.a0 = null;
        if (this.E) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.A = charSequence;
        this.B = g(charSequence);
        this.W = null;
        if (this.E) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        Rect rect = this.g0;
        int i3 = this.P;
        int i4 = this.Q;
        int i5 = this.R;
        int i6 = this.S;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.m;
        Rect d = drawable != null ? r.d(drawable) : r.c;
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (d != null) {
                int i8 = d.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = d.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = d.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = d.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                    this.r.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.r.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.m;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.O + rect.right;
            this.m.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                lf0.l(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.k(drawable, f, f2);
        }
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            lf0.k(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.m;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.r;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!h0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.M;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.y : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (h0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.M;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.y : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return so2.t(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.E;
    }

    public boolean getSplitTrack() {
        return this.z;
    }

    public int getSwitchMinWidth() {
        return this.x;
    }

    public int getSwitchPadding() {
        return this.y;
    }

    public CharSequence getTextOff() {
        return this.C;
    }

    public CharSequence getTextOn() {
        return this.A;
    }

    public Drawable getThumbDrawable() {
        return this.m;
    }

    protected final float getThumbPosition() {
        return this.L;
    }

    public int getThumbTextPadding() {
        return this.w;
    }

    public ColorStateList getThumbTintList() {
        return this.n;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.o;
    }

    public Drawable getTrackDrawable() {
        return this.r;
    }

    public ColorStateList getTrackTintList() {
        return this.s;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.t;
    }

    void j() {
        setTextOnInternal(this.A);
        setTextOffInternal(this.C);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.c0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.c0.end();
        this.c0 = null;
    }

    public void m(Context context, int i) {
        e0 t = e0.t(context, i, v22.c3);
        ColorStateList c = t.c(v22.g3);
        if (c != null) {
            this.V = c;
        } else {
            this.V = getTextColors();
        }
        int f = t.f(v22.d3, 0);
        if (f != 0) {
            float f2 = f;
            if (f2 != this.U.getTextSize()) {
                this.U.setTextSize(f2);
                requestLayout();
            }
        }
        o(t.k(v22.e3, -1), t.k(v22.f3, -1));
        if (t.a(v22.n3, false)) {
            this.b0 = new i4(getContext());
        } else {
            this.b0 = null;
        }
        setTextOnInternal(this.A);
        setTextOffInternal(this.C);
        t.x();
    }

    public void n(Typeface typeface, int i) {
        if (i <= 0) {
            this.U.setFakeBoldText(false);
            this.U.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i) : Typeface.create(typeface, i);
            setSwitchTypeface(defaultFromStyle);
            int i2 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i;
            this.U.setFakeBoldText((i2 & 1) != 0);
            this.U.setTextSkewX((i2 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, i0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.g0;
        Drawable drawable = this.r;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.Q;
        int i2 = this.S;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.m;
        if (drawable != null) {
            if (!this.z || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect d = r.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += d.left;
                rect.right -= d.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.W : this.a0;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.V;
            if (colorStateList != null) {
                this.U.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.U.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.A : this.C;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int width;
        int i6;
        int i7;
        int i8;
        int i9;
        super.onLayout(z, i, i2, i3, i4);
        int i10 = 0;
        if (this.m != null) {
            Rect rect = this.g0;
            Drawable drawable = this.r;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect d = r.d(this.m);
            i5 = Math.max(0, d.left - rect.left);
            i10 = Math.max(0, d.right - rect.right);
        } else {
            i5 = 0;
        }
        if (h0.b(this)) {
            i6 = getPaddingLeft() + i5;
            width = ((this.M + i6) - i5) - i10;
        } else {
            width = (getWidth() - getPaddingRight()) - i10;
            i6 = (width - this.M) + i5 + i10;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i7 = this.N;
            i8 = paddingTop - (i7 / 2);
        } else {
            if (gravity == 80) {
                i9 = getHeight() - getPaddingBottom();
                i8 = i9 - this.N;
                this.P = i6;
                this.Q = i8;
                this.S = i9;
                this.R = width;
            }
            i8 = getPaddingTop();
            i7 = this.N;
        }
        i9 = i7 + i8;
        this.P = i6;
        this.Q = i8;
        this.S = i9;
        this.R = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.E) {
            if (this.W == null) {
                this.W = i(this.B);
            }
            if (this.a0 == null) {
                this.a0 = i(this.D);
            }
        }
        Rect rect = this.g0;
        Drawable drawable = this.m;
        int i5 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i3 = (this.m.getIntrinsicWidth() - rect.left) - rect.right;
            i4 = this.m.getIntrinsicHeight();
        } else {
            i3 = 0;
            i4 = 0;
        }
        this.O = Math.max(this.E ? Math.max(this.W.getWidth(), this.a0.getWidth()) + (this.w * 2) : 0, i3);
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.r.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.m;
        if (drawable3 != null) {
            Rect d = r.d(drawable3);
            i6 = Math.max(i6, d.left);
            i7 = Math.max(i7, d.right);
        }
        int max = this.T ? Math.max(this.x, (this.O * 2) + i6 + i7) : this.x;
        int max2 = Math.max(i5, i4);
        this.M = max;
        this.N = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.A : this.C;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r0 != 3) goto L44;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.J
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9f
            r2 = 2
            if (r0 == r1) goto L8b
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L8b
            goto Lb9
        L16:
            int r0 = r6.F
            if (r0 == r1) goto L57
            if (r0 == r2) goto L1e
            goto Lb9
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.H
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3d
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L39
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L3d
        L39:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
        L3d:
            boolean r0 = androidx.appcompat.widget.h0.b(r6)
            if (r0 == 0) goto L44
            float r2 = -r2
        L44:
            float r0 = r6.L
            float r0 = r0 + r2
            float r0 = f(r0, r4, r3)
            float r2 = r6.L
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L56
            r6.H = r7
            r6.setThumbPosition(r0)
        L56:
            return r1
        L57:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.H
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.G
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7d
            float r4 = r6.I
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.G
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb9
        L7d:
            r6.F = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.H = r0
            r6.I = r3
            return r1
        L8b:
            int r0 = r6.F
            if (r0 != r2) goto L96
            r6.q(r7)
            super.onTouchEvent(r7)
            return r1
        L96:
            r0 = 0
            r6.F = r0
            android.view.VelocityTracker r0 = r6.J
            r0.clear()
            goto Lb9
        L9f:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb9
            boolean r3 = r6.h(r0, r2)
            if (r3 == 0) goto Lb9
            r6.F = r1
            r6.H = r0
            r6.I = r2
        Lb9:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (isChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(isChecked);
        } else {
            d();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(so2.u(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
        setTextOnInternal(this.A);
        setTextOffInternal(this.C);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z) {
        this.T = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.E != z) {
            this.E = z;
            requestLayout();
            if (z) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.z = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.x = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.y = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.U.getTypeface() == null || this.U.getTypeface().equals(typeface)) && (this.U.getTypeface() != null || typeface == null)) {
            return;
        }
        this.U.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.m;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.m = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f) {
        this.L = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(a7.b(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.w = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.n = colorStateList;
        this.p = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.o = mode;
        this.q = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.r = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(a7.b(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.s = colorStateList;
        this.u = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.t = mode;
        this.v = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.m || drawable == this.r;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = null;
        this.o = null;
        this.p = false;
        this.q = false;
        this.s = null;
        this.t = null;
        this.u = false;
        this.v = false;
        this.J = VelocityTracker.obtain();
        this.T = true;
        this.g0 = new Rect();
        a0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.U = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = v22.N2;
        e0 v = e0.v(context, attributeSet, iArr, i, 0);
        ix2.o0(this, context, iArr, attributeSet, v.r(), i, 0);
        Drawable g = v.g(v22.Q2);
        this.m = g;
        if (g != null) {
            g.setCallback(this);
        }
        Drawable g2 = v.g(v22.Z2);
        this.r = g2;
        if (g2 != null) {
            g2.setCallback(this);
        }
        setTextOnInternal(v.p(v22.O2));
        setTextOffInternal(v.p(v22.P2));
        this.E = v.a(v22.R2, true);
        this.w = v.f(v22.W2, 0);
        this.x = v.f(v22.T2, 0);
        this.y = v.f(v22.U2, 0);
        this.z = v.a(v22.S2, false);
        ColorStateList c = v.c(v22.X2);
        if (c != null) {
            this.n = c;
            this.p = true;
        }
        PorterDuff.Mode e = r.e(v.k(v22.Y2, -1), null);
        if (this.o != e) {
            this.o = e;
            this.q = true;
        }
        if (this.p || this.q) {
            b();
        }
        ColorStateList c2 = v.c(v22.a3);
        if (c2 != null) {
            this.s = c2;
            this.u = true;
        }
        PorterDuff.Mode e2 = r.e(v.k(v22.b3, -1), null);
        if (this.t != e2) {
            this.t = e2;
            this.v = true;
        }
        if (this.u || this.v) {
            c();
        }
        int n = v.n(v22.V2, 0);
        if (n != 0) {
            m(context, n);
        }
        p pVar = new p(this);
        this.d0 = pVar;
        pVar.m(attributeSet, i);
        v.x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.G = viewConfiguration.getScaledTouchSlop();
        this.K = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
