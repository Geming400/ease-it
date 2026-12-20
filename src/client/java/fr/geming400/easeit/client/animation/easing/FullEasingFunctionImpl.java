package fr.geming400.easeit.client.animation.easing;

import org.apache.commons.lang3.function.TriFunction;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiFunction;
import java.util.function.Function;

class FullEasingFunctionImpl<T extends Number> implements BaseEasing.FullEasingFunction<T> {
    private final EasingType easingType;
    private final Function<Double, T> normalFunc;
    private final BiFunction<Double, T, T> maxFunc;
    private final TriFunction<Double, T, T, T> minMaxFunc;
    private final BaseEasing.EasingConverter<Integer> intConverter;
    private final BaseEasing.EasingConverter<Float> floatConverter;
    private final BaseEasing.EasingConverter<Double> doubleConverter;

    FullEasingFunctionImpl(
            EasingType easingType,
            Function<Double, T> normalFunc,
            BiFunction<Double, T, T> maxFunc,
            TriFunction<Double, T, T, T> minMaxFunc,
            BaseEasing.EasingConverter<Integer> intConverter,
            BaseEasing.EasingConverter<Float> floatConverter,
            BaseEasing.EasingConverter<Double> doubleConverter
    ) {
        this.easingType = easingType;

        this.normalFunc = normalFunc;
        this.maxFunc = maxFunc;
        this.minMaxFunc = minMaxFunc;

        this.intConverter = intConverter;
        this.floatConverter = floatConverter;
        this.doubleConverter = doubleConverter;
    }

    private <N extends Number> BaseEasing.FullEasingFunction<N> copyAsNumber(BaseEasing.EasingConverter<N> converter) {
        return BaseEasing.FullEasingFunction.of(converter.convert(), this.easingType);
    }

    @Override
    public T get(double x) {
        return this.normalFunc.apply(x);
    }

    @Override
    @NotNull
    public T get(double x, T to) {
        return this.maxFunc.apply(x, to);
    }

    @Override
    @NotNull
    public T get(double x, T from, T to) {
        return this.minMaxFunc.apply(x, from, to);
    }

    @Override
    @NotNull
    public BaseEasing.FullEasingFunction<Integer> copyAsInt() {
        return this.copyAsNumber(this.intConverter);
    }

    @Override
    @NotNull
    public BaseEasing.FullEasingFunction<Float> copyAsFloat() {
        return this.copyAsNumber(this.floatConverter);
    }

    @Override
    @NotNull
    public BaseEasing.FullEasingFunction<Double> copyAsDouble() {
        return this.copyAsNumber(this.doubleConverter);
    }
}
