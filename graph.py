import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns
import glob
import numpy as np
import random

def read_and_plot_csv_exp1():
    file_path = './output/outputExp1.csv'
    df = pd.read_csv(file_path)
    
    dfCoste = df[['Move-EmptyOffer', 'Move-Swap', 'Move-Swap2x1','Initial Value']]
    dfSteps = df[['Move-EmptyOfferSteps','Move-SwapSteps', 'Move-Swap2x1Steps']]
    dfTime = df[['Move-EmptyOfferTime', 'Move-SwapTime', 'Move-Swap2x1Time']]

    df_media_coste = pd.DataFrame(dfCoste.mean()).T
    df_media_coste.columns = dfCoste.columns

    df_media_steps = pd.DataFrame(dfSteps.mean()).T
    df_media_steps.columns = dfSteps.columns

    df_media_time = pd.DataFrame(dfTime.mean()).T
    df_media_time.columns = dfTime.columns

    print("\nMedia Coste DataFrame:")
    print(df_media_coste)

    print("\nMedia Steps DataFrame:")
    print(df_media_steps)

    print("\nMedia Time DataFrame:")
    print(df_media_time)

    fig, axs = plt.subplots(1, 3, figsize=(15, 5))

    sns.boxplot(data=dfCoste, ax=axs[0])
    axs[0].set_title('Cost Plot')
    axs[0].set_ylabel('Values')

    sns.boxplot(data=dfSteps, ax=axs[1])
    axs[1].set_title('Steps Plot')
    axs[1].set_ylabel('Values')

    sns.boxplot(data=dfTime, ax=axs[2])
    axs[2].set_title('Time Plot')
    axs[2].set_ylabel('Values')

    plt.tight_layout()
    plt.show()

    random_indices = df.sample(10).index

    df_combined = pd.concat([dfCoste, dfSteps, dfTime], axis=1)

    with open('output_exp1_random_rows.txt', 'w') as f:
        f.write(f"Selected random indices: {random_indices.tolist()}\n\n")
        f.write("Randomly selected rows (Cost, Steps, Time in the same row):\n")
        f.write(df_combined.loc[random_indices].to_string() + '\n')

def read_and_plot_csv_exp2():
    file_path = './output/outputExp2.csv'
    df = pd.read_csv(file_path)

    dfCosteInicial = df[['Strat0InitValue', 'Strat1InitValue']]
    dfCoste = df[['Strat0Cost','Strat1Cost']]
    dfSteps = df[['Strat0Steps', 'Strat1Steps']]
    dfTime = df[['Strat0Time','Strat1Time']]
    dfComparacionCostes = df[['Strat0InitValue', 'Strat1InitValue', 'Strat0Cost','Strat1Cost']]

    df_media_coste = pd.DataFrame(dfCoste.mean()).T
    df_media_coste.columns = dfCoste.columns

    df_media_coste_initial = pd.DataFrame(dfCosteInicial.mean()).T
    df_media_coste_initial.columns = dfCosteInicial.columns

    df_media_steps = pd.DataFrame(dfSteps.mean()).T
    df_media_steps.columns = dfSteps.columns

    df_media_time = pd.DataFrame(dfTime.mean()).T
    df_media_time.columns = dfTime.columns

    print("\nMedia Coste DataFrame:")
    print(df_media_coste)

    print("\nMedia Coste Inicial DataFrame:")
    print(df_media_coste_initial)

    print("\nMedia Steps DataFrame:")
    print(df_media_steps)

    print("\nMedia Time DataFrame:")
    print(df_media_time)

    fig, axs = plt.subplots(1, 4, figsize=(15, 5))

    sns.boxplot(data=dfCoste, ax=axs[1])
    axs[1].set_title('Cost Plot')
    axs[1].set_ylabel('Values')

    sns.boxplot(data=dfCosteInicial, ax=axs[0])
    axs[0].set_title('Initial Cost Plot')
    axs[0].set_ylabel('Values')

    sns.boxplot(data=dfSteps, ax=axs[2])
    axs[2].set_title('Steps Plot')
    axs[2].set_ylabel('Values')

    sns.boxplot(data=dfTime, ax=axs[3])
    axs[3].set_title('Time Plot')
    axs[3].set_ylabel('Values')

    plt.tight_layout()
    plt.show()

    plt.figure(figsize=(10, 5))

    sns.boxplot(data=dfComparacionCostes, ax=plt.gca())
    plt.title('Line Plot of Costs (Intial & Final)')
    plt.ylabel('Values')
    plt.xlabel('Index')

    plt.show()

    random_indices = df.sample(10).index

    df_combined = pd.concat([dfCosteInicial, dfCoste, dfSteps, dfTime], axis=1)

    with open('output_exp2_random_rows.txt', 'w') as f:
        f.write(f"Selected random indices: {random_indices.tolist()}\n\n")
        f.write("Randomly selected rows (Cost, Steps, Time in the same row):\n")
        f.write(df_combined.loc[random_indices].to_string() + '\n')

def read_and_plot_csv_exp4():
    file_paths = glob.glob('./output/outputExp4_*.csv')

    dataframes = []

    for file_path in file_paths:
        df = pd.read_csv(file_path)
        dataframes.append(df)

    if all(df.shape == dataframes[0].shape for df in dataframes):
        average_df = sum(dataframes) / len(dataframes)
        index_values = average_df.index * 0.2 + 1.2
        index_values2 = average_df.index * 50 + 100
        dfTime1 = average_df[['Strat1Time']]
        dfTime2 = average_df[['Strat2Time']]
        dfCoste1 = average_df[['Strat1Cost']]
        dfCoste2 = average_df[['Strat2Cost']]

        plt.figure(figsize=(10, 5))
        sns.lineplot(x =index_values, y=dfTime1.values.ravel(), ax=plt.gca())
        plt.title('Time when increasing proportion of transportable weight')
        plt.ylabel('Time (ms)')
        plt.xlabel('Proportion')
        plt.show()

        plt.figure(figsize=(10, 5))
        sns.lineplot(x =index_values2, y=dfTime2.values.ravel(), ax=plt.gca())
        plt.title('Time when increasing number of packages')
        plt.ylabel('Time (ms)')
        plt.xlabel('Nº Packages')
        plt.show()


        dfCoste1 = average_df[['Strat1Cost']]
        dfCoste2 = average_df[['Strat2Cost']]
        plt.figure(figsize=(10, 5))
        sns.lineplot(x =index_values, y=dfCoste1.values.ravel(), ax=plt.gca())
        plt.title('Cost when increasing proportion of transportable weight')
        plt.ylabel('Cost')
        plt.xlabel('Proportion')
        plt.show()

        plt.figure(figsize=(10, 5))
        sns.lineplot(x =index_values2, y=dfCoste2.values.ravel(), ax=plt.gca())
        plt.title('Cost when increasing number of packages')
        plt.ylabel('Cost')
        plt.xlabel('Nº Packages')
        plt.show()
    else:
        raise ValueError("All DataFrames must have the same shape.")

def read_and_plot_csv_exp6():
    file_paths = glob.glob('./output/outputExp6_*.csv')

    pesoFelicidad = np.array([0.1, 0.2, 0.3])
    magnitudFelicidad = np.array([50.0, 30.0, 10.0])
    magnitudCoste = np.array([1000.0, 1200.0, 800.0])

    pesoCoste = 1 - pesoFelicidad

    etiquetas = []
    l = 0
    r = 0
    for j in range(len(pesoFelicidad)):
        for i in range(len(magnitudFelicidad)):
            for k in range(len(magnitudCoste)):
                if pesoFelicidad[j] == 0.1 and pesoCoste[j] == 0.9 and magnitudFelicidad[i] == 50 and magnitudCoste[k] == 1200:
                    r = l
                etiqueta = (f"Index: {l}, wH: {pesoFelicidad[j]:.2f}, wC: {pesoCoste[j]:.2f}, "
                            f"mH: {magnitudFelicidad[i]:.1f}, mC: {magnitudCoste[k]:.1f}")
                l += 1
                etiquetas.append(etiqueta)

    dataframes = []

    for file_path in file_paths:
        df = pd.read_csv(file_path)
        dataframes.append(df)


    if all(df.shape == dataframes[0].shape for df in dataframes):
        average_df = sum(dataframes) / len(dataframes)
        dfTime1 = average_df[['Strat1Time']]
        dfCoste1 = average_df[['Strat1Cost']]
        dfHappiness1 = average_df[['Strat1Happiness']]
        plt.figure(figsize=(15, 11))

        scatter = plt.scatter(dfCoste1.values.ravel(), dfHappiness1.values.ravel(),
                      s=dfTime1.values.ravel() * 10,
                      c=dfTime1.values.ravel(),
                      cmap='viridis', alpha=0.5)

        plt.colorbar(scatter, label='Time (ms)')

        for i in range(len(dfCoste1.values.ravel())):
            plt.text(dfCoste1.values[i], dfHappiness1.values.ravel()[i],
                    str(i), fontsize=9, ha='center', va='center')

        handles = [plt.Line2D([0], [0], marker='o', color='w', markerfacecolor='gray', markersize=10, label=etiquetas[i]) for i in range(len(etiquetas))]
        plt.legend(handles=handles, loc='upper center', bbox_to_anchor=(0.5, -0.2), ncol=2, fontsize='small')

        plt.title('Cost, Happiness and Time')
        plt.xlabel('Cost')
        plt.ylabel('Happiness')

        plt.tight_layout()
        plt.show()

    else:
        raise ValueError("All DataFrames must have the same shape.")

    random_indices = df.index
    df_combined = pd.concat([dfCoste1, dfHappiness1, dfTime1], axis=1)
    selected_rows = df_combined.loc[random_indices]
    selected_rows['Etiqueta'] = [etiquetas[i] for i in random_indices]

    with open('output_exp6_random_rows.txt', 'w') as f:
        f.write("Randomly selected rows (Cost, Steps, Time in the same row):\n")
        f.write(selected_rows.to_string(index=True) + '\n')


def read_and_plot_csv_exp3():
    file_paths = glob.glob('./output/outputExp3_*_.csv')

    dataframes = []

    for file_path in file_paths:
        df = pd.read_csv(file_path)
        dataframes.append(df)

    K = np.array([1,5,25,50,75])
    Lambda = np.array([0.99,0.95,0.9,0.5,0.1,0.001])
    steps = [1000, 5000, 10000]
    stiter = [10, 50, 100]

    etiquetas = []

    s = 0
    for j in range(len(steps)):
        for k in range(len(stiter)):
            for l in range(len(K)):
                for r in range(len(Lambda)):
                    etiqueta = (f"steps: {steps[j]}, stiter: {stiter[k]}, K: {K[l]:.2f}, Lambda: {Lambda[r]:.3f}")
                    etiquetas.append(etiqueta)
                    s += 1

    final_cost_list = []
    initial_cost_list = []
    cost_ratio_list = []

    for df in dataframes:
        final_cost = df['Final Cost SimAnn']
        initial_cost = df['Initial Cost']
        cost_ratio = final_cost / initial_cost

        final_cost_list.append(final_cost)
        initial_cost_list.append(initial_cost)
        cost_ratio_list.append(cost_ratio)

    df_final_cost = pd.concat(final_cost_list, axis=1)
    df_initial_cost = pd.concat(initial_cost_list, axis=1)
    df_cost_ratio = pd.concat(cost_ratio_list, axis=1)

    for i in range(len(dataframes)):
        df_final_cost.columns.values[i] = str(i)
        df_initial_cost.columns.values[i] = str(i)
        df_cost_ratio.columns.values[i] = str(i)

    cost_ratio_means = df_cost_ratio.mean()
    min_ratio_index = cost_ratio_means.nsmallest(10).index

    min_ratio_index = list(min_ratio_index)
    min_ratio_index.extend(random.sample([x for x in range(len(etiquetas)) if x not in min_ratio_index], 10))
    dataframes = [dataframes[i] for i in min_ratio_index]
    etiquetas = [etiquetas[i] for i in min_ratio_index]
    for index, et in enumerate(etiquetas):
        etiquetas[index] = f"Index: {index}, {et}"

    final_cost_list = []
    initial_cost_list = []
    cost_ratio_list = []

    cost_to_table = []
    time_to_table = []
    median_to_table = []
    for df in dataframes:
        final_cost = df['Final Cost SimAnn']
        initial_cost = df['Initial Cost']
        cost_to_table.append(df['Final Cost SimAnn'].mean())
        median_to_table.append(df['Final Cost SimAnn'].median())
        time_to_table.append(df['Time SimAnn'].mean())
        cost_ratio = final_cost / initial_cost

        final_cost_list.append(final_cost)
        initial_cost_list.append(initial_cost)
        cost_ratio_list.append(cost_ratio)

    df_table = pd.DataFrame({
        'Etiqueta': etiquetas,
        'Final Cost': cost_to_table,
        'Median Cost': median_to_table,
        'Time': time_to_table
    })

    pd.set_option('display.max_rows', None)
    pd.set_option('display.max_columns', None)
    pd.set_option('display.width', None)
    pd.set_option('display.max_colwidth', None)
    print(df_table)
    df_final_cost = pd.concat(final_cost_list, axis=1)
    df_initial_cost = pd.concat(initial_cost_list, axis=1)
    df_cost_ratio = pd.concat(cost_ratio_list, axis=1)

    for i in range(len(dataframes)):
        df_final_cost.columns.values[i] = str(i)
        df_initial_cost.columns.values[i] = str(i)
        df_cost_ratio.columns.values[i] = str(i)

    cost_ratio_means = df_cost_ratio.mean()
    time_list = []
    for df in dataframes:
        time_list.append(df["Time SimAnn"])

    df_time = pd.concat(time_list, axis=1)

    for i in range(len(dataframes)):
        df_time.columns.values[i] = str(i)

    fig, axs = plt.subplots(1, 2, figsize=(10, 5))

    sns.boxplot(data=df_final_cost, ax=axs[0])
    axs[0].set_title("Final Cost Simulated Annealing")
    axs[0].set_ylabel('Final Cost')
    axs[0].set_xlabel('Index')

    axs[0].set_xticklabels(df_final_cost.columns)

    sns.boxplot(data=df_time, ax=axs[1])
    axs[1].set_title("Simulated Annealing Time")
    axs[1].set_ylabel('Time (ms)')
    axs[1].set_xlabel('Index')

    axs[1].set_xticklabels(df_time.columns)

    plt.tight_layout()
    plt.show()

    fig, ax = plt.subplots(figsize=(15, 7))

    handles = [plt.Line2D([0], [0], marker='o', color='w', markerfacecolor='gray', markersize=10, label=etiquetas[i]) for i in range(len(etiquetas))]

    fig.legend(handles=handles, loc='center', ncol=3, fontsize='small')

    ax.axis('off')

    plt.subplots_adjust(top=0.5, bottom=0.1)
    plt.show()

def read_and_plot_csv_exp7():
    file_paths = glob.glob('./output/outputExp7_*.csv')

    pesoFelicidad = np.array([0.1, 0.2, 0.3])
    magnitudFelicidad = np.array([50.0, 30.0, 10.0])
    magnitudCoste = np.array([1000.0, 1200.0, 800.0])

    pesoCoste = 1 - pesoFelicidad

    etiquetas = []
    l = 0
    for j in range(len(pesoFelicidad)):
        for i in range(len(magnitudFelicidad)):
            for k in range(len(magnitudCoste)):
                etiqueta = (f"Index: {l}, wH: {pesoFelicidad[j]:.2f}, wC: {pesoCoste[j]:.2f}, "
                            f"mH: {magnitudFelicidad[i]:.1f}, mC: {magnitudCoste[k]:.1f}")
                l += 1
                etiquetas.append(etiqueta)

    dataframes = []

    for file_path in file_paths:
        df = pd.read_csv(file_path)
        dataframes.append(df)

    if all(df.shape == dataframes[0].shape for df in dataframes):
        average_df = sum(dataframes) / len(dataframes)
        dfTime1 = average_df[['Strat1Time']]
        dfCoste1 = average_df[['Strat1Cost']]
        dfHappiness1 = average_df[['Strat1Happiness']]
        plt.figure(figsize=(10, 7))

        scatter = plt.scatter(dfCoste1.values.ravel(), dfHappiness1.values.ravel(),
                              s=dfTime1.values.ravel() * 10,
                              c=dfTime1.values.ravel(),
                              cmap='viridis', alpha=0.5)

        plt.colorbar(scatter, label='Time (ms)')

        for i in range(len(dfCoste1.values.ravel())):
            plt.text(dfCoste1.values.ravel()[i], dfHappiness1.values.ravel()[i],
                     str(i), fontsize=9, ha='center', va='center')

        plt.title('Cost, Happiness and Time (Simulated Annealing)')
        plt.xlabel('Cost')
        plt.ylabel('Happiness')

        plt.tight_layout()
        plt.show()

        fig, ax = plt.subplots(figsize=(15, 7))

        handles = [plt.Line2D([0], [0], marker='o', color='w', markerfacecolor='gray', markersize=10, label=etiquetas[i]) for i in range(len(etiquetas))]

        fig.legend(handles=handles, loc='center', ncol=3, fontsize='small')

        ax.axis('off')

        plt.subplots_adjust(top=0.5, bottom=0.1)
        plt.show()

    else:
        raise ValueError("All DataFrames must have the same shape.")

    random_indices = df.index
    df_combined = pd.concat([dfCoste1, dfHappiness1, dfTime1], axis=1)
    selected_rows = df_combined.loc[random_indices]
    selected_rows['Etiqueta'] = [etiquetas[i] for i in random_indices]

    with open('output_exp7_random_rows.txt', 'w') as f:
        f.write("Randomly selected rows (Cost, Steps, Time in the same row):\n")

        f.write(selected_rows.to_string(index=True) + '\n')

read_and_plot_csv_exp3()
