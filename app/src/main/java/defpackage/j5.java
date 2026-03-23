package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class j5 extends yw2 implements Animatable {
    private c n;
    private Context o;
    private ArgbEvaluator p;
    d q;
    private Animator.AnimatorListener r;
    ArrayList s;
    final Drawable.Callback t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            j5.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            j5.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            j5.this.unscheduleSelf(runnable);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(j5.this.s);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((f5) arrayList.get(i)).b(j5.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(j5.this.s);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((f5) arrayList.get(i)).c(j5.this);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends Drawable.ConstantState {
        int a;
        zw2 b;
        AnimatorSet c;
        ArrayList d;
        c8 e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.a = cVar.a;
                zw2 zw2Var = cVar.b;
                if (zw2Var != null) {
                    Drawable.ConstantState constantState = zw2Var.getConstantState();
                    if (resources != null) {
                        this.b = (zw2) constantState.newDrawable(resources);
                    } else {
                        this.b = (zw2) constantState.newDrawable();
                    }
                    zw2 zw2Var2 = (zw2) this.b.mutate();
                    this.b = zw2Var2;
                    zw2Var2.setCallback(callback);
                    this.b.setBounds(cVar.b.getBounds());
                    this.b.h(false);
                }
                ArrayList arrayList = cVar.d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.d = new ArrayList(size);
                    this.e = new c8(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = (Animator) cVar.d.get(i);
                        Animator clone = animator.clone();
                        String str = (String) cVar.e.get(animator);
                        clone.setTarget(this.b.d(str));
                        this.d.add(clone);
                        this.e.put(clone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.c == null) {
                this.c = new AnimatorSet();
            }
            this.c.playTogether(this.d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    j5() {
        this(null, null, null);
    }

    public static j5 a(Context context, int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            j5 j5Var = new j5(context);
            Drawable e = u42.e(context.getResources(), i, context.getTheme());
            j5Var.m = e;
            e.setCallback(j5Var.t);
            j5Var.q = new d(j5Var.m.getConstantState());
            return j5Var;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return b(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e2) {
            Log.e("AnimatedVDCompat", "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("AnimatedVDCompat", "parser error", e3);
            return null;
        }
    }

    public static j5 b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        j5 j5Var = new j5(context);
        j5Var.inflate(resources, xmlPullParser, attributeSet, theme);
        return j5Var;
    }

    private static void d(AnimatedVectorDrawable animatedVectorDrawable, f5 f5Var) {
        animatedVectorDrawable.registerAnimationCallback(f5Var.a());
    }

    private void e() {
        Animator.AnimatorListener animatorListener = this.r;
        if (animatorListener != null) {
            this.n.c.removeListener(animatorListener);
            this.r = null;
        }
    }

    private void f(String str, Animator animator) {
        animator.setTarget(this.n.b.d(str));
        c cVar = this.n;
        if (cVar.d == null) {
            cVar.d = new ArrayList();
            this.n.e = new c8();
        }
        this.n.d.add(animator);
        this.n.e.put(animator, str);
    }

    private static boolean h(AnimatedVectorDrawable animatedVectorDrawable, f5 f5Var) {
        boolean unregisterAnimationCallback;
        unregisterAnimationCallback = animatedVectorDrawable.unregisterAnimationCallback(f5Var.a());
        return unregisterAnimationCallback;
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.a(drawable, theme);
        }
    }

    public void c(f5 f5Var) {
        Drawable drawable = this.m;
        if (drawable != null) {
            d((AnimatedVectorDrawable) drawable, f5Var);
            return;
        }
        if (f5Var == null) {
            return;
        }
        if (this.s == null) {
            this.s = new ArrayList();
        }
        if (this.s.contains(f5Var)) {
            return;
        }
        this.s.add(f5Var);
        if (this.r == null) {
            this.r = new b();
        }
        this.n.c.addListener(this.r);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.m;
        if (drawable != null) {
            return lf0.b(drawable);
        }
        return false;
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.n.b.draw(canvas);
        if (this.n.c.isStarted()) {
            invalidateSelf();
        }
    }

    public boolean g(f5 f5Var) {
        Drawable drawable = this.m;
        if (drawable != null) {
            h((AnimatedVectorDrawable) drawable, f5Var);
        }
        ArrayList arrayList = this.s;
        if (arrayList == null || f5Var == null) {
            return false;
        }
        boolean remove = arrayList.remove(f5Var);
        if (this.s.size() == 0) {
            e();
        }
        return remove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.m;
        return drawable != null ? lf0.d(drawable) : this.n.b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.m;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.n.a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.m;
        return drawable != null ? lf0.e(drawable) : this.n.b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.m == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.m.getConstantState());
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.m;
        return drawable != null ? drawable.getIntrinsicHeight() : this.n.b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.m;
        return drawable != null ? drawable.getIntrinsicWidth() : this.n.b.getIntrinsicWidth();
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.m;
        return drawable != null ? drawable.getOpacity() : this.n.b.getOpacity();
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray k = rs2.k(resources, theme, attributeSet, b5.e);
                    int resourceId = k.getResourceId(0, 0);
                    if (resourceId != 0) {
                        zw2 b2 = zw2.b(resources, resourceId, theme);
                        b2.h(false);
                        b2.setCallback(this.t);
                        zw2 zw2Var = this.n.b;
                        if (zw2Var != null) {
                            zw2Var.setCallback(null);
                        }
                        this.n.b = b2;
                    }
                    k.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, b5.f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.o;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        f(string, s5.i(context, resourceId2));
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.n.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.m;
        return drawable != null ? lf0.h(drawable) : this.n.b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.m;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.n.c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.m;
        return drawable != null ? drawable.isStateful() : this.n.b.isStateful();
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.n.b.setBounds(rect);
        }
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.m;
        return drawable != null ? drawable.setLevel(i) : this.n.b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.m;
        return drawable != null ? drawable.setState(iArr) : this.n.b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.n.b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.j(drawable, z);
        } else {
            this.n.b.setAutoMirrored(z);
        }
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // defpackage.yw2, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.n(drawable, i);
        } else {
            this.n.b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.o(drawable, colorStateList);
        } else {
            this.n.b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.m;
        if (drawable != null) {
            lf0.p(drawable, mode);
        } else {
            this.n.b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.m;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.n.b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.m;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.n.c.isStarted()) {
                return;
            }
            this.n.c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.m;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.n.c.end();
        }
    }

    private j5(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.n.b.setColorFilter(colorFilter);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d extends Drawable.ConstantState {
        private final Drawable.ConstantState a;

        public d(Drawable.ConstantState constantState) {
            this.a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            j5 j5Var = new j5();
            Drawable newDrawable = this.a.newDrawable();
            j5Var.m = newDrawable;
            newDrawable.setCallback(j5Var.t);
            return j5Var;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            j5 j5Var = new j5();
            Drawable newDrawable = this.a.newDrawable(resources);
            j5Var.m = newDrawable;
            newDrawable.setCallback(j5Var.t);
            return j5Var;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            j5 j5Var = new j5();
            Drawable newDrawable = this.a.newDrawable(resources, theme);
            j5Var.m = newDrawable;
            newDrawable.setCallback(j5Var.t);
            return j5Var;
        }
    }

    private j5(Context context, c cVar, Resources resources) {
        this.p = null;
        this.r = null;
        this.s = null;
        a aVar = new a();
        this.t = aVar;
        this.o = context;
        if (cVar != null) {
            this.n = cVar;
        } else {
            this.n = new c(context, cVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
