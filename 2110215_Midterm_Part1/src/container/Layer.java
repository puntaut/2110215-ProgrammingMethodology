package container;

import function.Function;
import util.Activation;
import util.GenRandom;

public class Layer {
	private Neuron[] neurons;
	private Function function;
	
	public Layer(int inNeurons, int nNeurons, Function function) {
		this.neurons = new Neuron[nNeurons];
		this.function = function;
		
		for (int i = 0; i < nNeurons; i++) {
			double[] weights = new double[inNeurons];
			for (int j = 1; j < inNeurons; j++) {
				double min = Neuron.getMinWeightValue();
				double max = Neuron.getMaxWeightValue();
				weights[j] = GenRandom.randomDouble(min, max);
			}
			neurons[i] = new Neuron(weights, GenRandom.randomDouble(0,1));
		}
	}
	
	public Layer(double[] input) {
		Neuron[] neurons_arr = new Neuron[input.length];
		for (int i = 0; i < input.length; i++) {
			neurons_arr[i] = new Neuron(input[i]);
		}
		this.function = null;
		this.neurons = neurons_arr;
	}
	
	public double applyActivation(double x) {
		try {
			switch (function) {
				case SIGMOID:
					return Activation.sigmoid(x);
				case TANH:
					return Activation.tanh(x);
				case RELU:
					return Activation.relu(x);
				default:
					throw new IllegalArgumentException("Unknown activation function: " + function);
			}
		} catch (NullPointerException e) {
			throw new IllegalArgumentException("Unknown activation function: " + function);
		}
	}
	
	public double applyActivationDerivative(double x) {
		try {
			switch (function) {
				case SIGMOID:
					return Activation.sigmoidDerivative(x);
				case TANH:
					return Activation.tanhDerivative(x);
				case RELU:
					return Activation.reluDerivative(x);
				default:
					throw new IllegalArgumentException("Unknown activation function: " + function);
			}
		} catch (NullPointerException e) {
			throw new IllegalArgumentException("Unknown activation function: " + function);
		}
	}

	public Neuron[] getNeurons() {
		return neurons;
	}

	public void setNeurons(Neuron[] neurons) {
		this.neurons = neurons;
	}

	public Function getFunction() {
		return function;
	}

	public void setFunction(Function function) {
		this.function = function;
	}
	
	
}
