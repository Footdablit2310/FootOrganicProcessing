package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footlib.easy_register.builders.FERFluidBuilder;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;

public final class ModFluidProperties {

    public static final FERFluidBuilder.FluidProperties SYNGAS_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(-100).viscosity(1),
                    ModFluids.SYNGAS.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties BIO_OIL_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(900).viscosity(1500),
                    ModFluids.BIO_OIL.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties AROMATICS_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(800).viscosity(900),
                    ModFluids.AROMATICS.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties LIGHT_HC_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(-50).viscosity(5),
                    ModFluids.LIGHT_HC.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties HYDROCARBONS_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(700).viscosity(600),
                    ModFluids.HYDROCARBONS.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties CRACKED_GAS_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(-80).viscosity(3),
                    ModFluids.CRACKED_GAS.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties TAR_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(1200).viscosity(4000),
                    ModFluids.TAR.createDefaultBaseFlowingFluidProperty()
            );

    public static final FERFluidBuilder.FluidProperties METHANOL_PROPS =
            FERFluidBuilder.FluidProperties.createPropertySimple(
                    FluidType.Properties.create().density(790).viscosity(400),
                    ModFluids.METHANOL.createDefaultBaseFlowingFluidProperty()
            );

    private ModFluidProperties() {}
}