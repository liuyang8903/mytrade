package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import defpackage.ar1;
import defpackage.j12;
import defpackage.wz1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class g {
    private static int a(Fragment fragment, boolean z, boolean z2) {
        return z2 ? z ? fragment.e0() : fragment.f0() : z ? fragment.O() : fragment.R();
    }

    static a b(Context context, Fragment fragment, boolean z, boolean z2) {
        int a0 = fragment.a0();
        int a2 = a(fragment, z, z2);
        fragment.W1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.T;
        if (viewGroup != null) {
            int i = j12.c;
            if (viewGroup.getTag(i) != null) {
                fragment.T.setTag(i, null);
            }
        }
        ViewGroup viewGroup2 = fragment.T;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation P0 = fragment.P0(a0, z, a2);
        if (P0 != null) {
            return new a(P0);
        }
        Animator Q0 = fragment.Q0(a0, z, a2);
        if (Q0 != null) {
            return new a(Q0);
        }
        if (a2 == 0 && a0 != 0) {
            a2 = d(context, a0, z);
        }
        if (a2 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(a2));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, a2);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, a2);
                if (loadAnimator != null) {
                    return new a(loadAnimator);
                }
            } catch (RuntimeException e2) {
                if (equals) {
                    throw e2;
                }
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a2);
                if (loadAnimation2 != null) {
                    return new a(loadAnimation2);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i, boolean z) {
        if (i == 4097) {
            return z ? wz1.e : wz1.f;
        }
        if (i == 8194) {
            return z ? wz1.a : wz1.b;
        }
        if (i == 8197) {
            return z ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i == 4099) {
            return z ? wz1.c : wz1.d;
        }
        if (i != 4100) {
            return -1;
        }
        return z ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        public final Animation a;
        public final Animator b;

        a(Animation animation) {
            this.a = animation;
            this.b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.a = null;
            this.b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b extends AnimationSet implements Runnable {
        private final ViewGroup m;
        private final View n;
        private boolean o;
        private boolean p;
        private boolean q;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.q = true;
            this.m = viewGroup;
            this.n = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.q = true;
            if (this.o) {
                return !this.p;
            }
            if (!super.getTransformation(j, transformation)) {
                this.o = true;
                ar1.a(this.m, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o || !this.q) {
                this.m.endViewTransition(this.n);
                this.p = true;
            } else {
                this.q = false;
                this.m.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.q = true;
            if (this.o) {
                return !this.p;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.o = true;
                ar1.a(this.m, this);
            }
            return true;
        }
    }
}
